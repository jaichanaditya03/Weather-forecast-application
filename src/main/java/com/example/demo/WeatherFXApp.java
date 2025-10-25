package com.example.demo;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;

public class WeatherFXApp extends Application {
	
	private ConfigurableApplicationContext springContext;
	private WeatherService weatherService;
	private WeatherRepository weatherRepository;
	
	private TextField cityField;
	private Label cityLabel;
	private Label temperatureLabel;
	private Label descriptionLabel;
	private Label humidityLabel;
	private ImageView weatherIcon;
	private Label statusLabel;
	private ListView<String> historyListView;
	
	@Override
	public void init() {
		// Initialize Spring Boot context
		springContext = new SpringApplicationBuilder(WeatherForecastAppApplication.class)
				.headless(false)
				.run();
		
		// Get beans from Spring context
		weatherService = springContext.getBean(WeatherService.class);
		weatherRepository = springContext.getBean(WeatherRepository.class);
	}
	
	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("Weather Forecast Desktop App");
		
		// Main layout
		BorderPane root = new BorderPane();
		root.setPadding(new Insets(20));
		root.setStyle("-fx-background-color: linear-gradient(to bottom right, #667eea, #764ba2);");
		
		// Center content
		VBox centerBox = createCenterContent();
		root.setCenter(centerBox);
		
		// Right sidebar with history
		VBox historyBox = createHistoryPanel();
		root.setRight(historyBox);
		
		// Create scene
		Scene scene = new Scene(root, 900, 600);
		primaryStage.setScene(scene);
		primaryStage.show();
		
		// Load initial history
		loadHistory();
	}
	
	private VBox createCenterContent() {
		VBox vbox = new VBox(15);
		vbox.setAlignment(Pos.CENTER);
		vbox.setPadding(new Insets(20));
		vbox.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
		vbox.setMaxWidth(500);
		
		// Title
		Label titleLabel = new Label("🌤️ Weather Forecast");
		titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
		titleLabel.setStyle("-fx-text-fill: #333;");
		
		Label subtitleLabel = new Label("Enter a city name to get current weather");
		subtitleLabel.setStyle("-fx-text-fill: #666; -fx-font-size: 14;");
		
		// Search box
		HBox searchBox = new HBox(10);
		searchBox.setAlignment(Pos.CENTER);
		
		cityField = new TextField();
		cityField.setPromptText("e.g., London, New York, Tokyo");
		cityField.setPrefWidth(300);
		cityField.setStyle("-fx-font-size: 14; -fx-padding: 10;");
		
		Button searchButton = new Button("Get Weather");
		searchButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white; " +
				"-fx-font-size: 14; -fx-font-weight: bold; -fx-padding: 10 20;");
		searchButton.setOnAction(e -> fetchWeather());
		
		// Enter key support
		cityField.setOnAction(e -> fetchWeather());
		
		searchBox.getChildren().addAll(cityField, searchButton);
		
		// Weather display area
		VBox weatherBox = new VBox(10);
		weatherBox.setAlignment(Pos.CENTER);
		weatherBox.setPadding(new Insets(20, 0, 0, 0));
		
		cityLabel = new Label();
		cityLabel.setFont(Font.font("System", FontWeight.BOLD, 24));
		cityLabel.setStyle("-fx-text-fill: #333;");
		
		weatherIcon = new ImageView();
		weatherIcon.setFitWidth(100);
		weatherIcon.setFitHeight(100);
		
		temperatureLabel = new Label();
		temperatureLabel.setFont(Font.font("System", FontWeight.BOLD, 48));
		temperatureLabel.setStyle("-fx-text-fill: #667eea;");
		
		descriptionLabel = new Label();
		descriptionLabel.setFont(Font.font("System", 18));
		descriptionLabel.setStyle("-fx-text-fill: #666;");
		
		humidityLabel = new Label();
		humidityLabel.setStyle("-fx-text-fill: #666; -fx-font-size: 14;");
		
		weatherBox.getChildren().addAll(cityLabel, weatherIcon, temperatureLabel, 
				descriptionLabel, humidityLabel);
		
		// Status label
		statusLabel = new Label();
		statusLabel.setStyle("-fx-font-size: 12; -fx-padding: 10;");
		statusLabel.setWrapText(true);
		statusLabel.setMaxWidth(450);
		statusLabel.setAlignment(Pos.CENTER);
		
		vbox.getChildren().addAll(titleLabel, subtitleLabel, searchBox, weatherBox, statusLabel);
		
		return vbox;
	}
	
	private VBox createHistoryPanel() {
		VBox vbox = new VBox(10);
		vbox.setPadding(new Insets(20));
		vbox.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
		vbox.setPrefWidth(250);
		vbox.setMaxWidth(250);
		
		Label historyTitle = new Label("📋 Recent Searches");
		historyTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
		historyTitle.setStyle("-fx-text-fill: #333;");
		
		historyListView = new ListView<>();
		historyListView.setPrefHeight(400);
		historyListView.setStyle("-fx-font-size: 13;");
		
		// Click on history item to search
		historyListView.setOnMouseClicked(e -> {
			String selected = historyListView.getSelectionModel().getSelectedItem();
			if (selected != null) {
				cityField.setText(selected);
				fetchWeather();
			}
		});
		
		Button refreshButton = new Button("🔄 Refresh History");
		refreshButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white; " +
				"-fx-font-size: 12; -fx-padding: 8 15;");
		refreshButton.setMaxWidth(Double.MAX_VALUE);
		refreshButton.setOnAction(e -> loadHistory());
		
		Button clearButton = new Button("🗑️ Clear All");
		clearButton.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; " +
				"-fx-font-size: 12; -fx-padding: 8 15;");
		clearButton.setMaxWidth(Double.MAX_VALUE);
		clearButton.setOnAction(e -> clearHistory());
		
		vbox.getChildren().addAll(historyTitle, historyListView, refreshButton, clearButton);
		
		return vbox;
	}
	
	private void fetchWeather() {
		String city = cityField.getText().trim();
		
		if (city.isEmpty()) {
			showError("City name cannot be empty");
			return;
		}
		
		// Show loading status
		statusLabel.setText("⏳ Fetching weather data...");
		statusLabel.setStyle("-fx-text-fill: #666; -fx-font-size: 12;");
		
		// Run in background thread
		new Thread(() -> {
			try {
				// Fetch weather from API
				Weather weather = weatherService.getWeatherByCity(city);
				
				// Save to MongoDB
				Weather savedWeather = weatherRepository.save(weather);
				
				// Update UI on JavaFX thread
				Platform.runLater(() -> {
					displayWeather(savedWeather);
					showSuccess("✓ Weather data fetched and saved successfully!");
					loadHistory();
				});
				
			} catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
				Platform.runLater(() -> showError("City not found: " + city + "\nPlease check the spelling."));
			} catch (org.springframework.web.client.HttpClientErrorException.Unauthorized e) {
				Platform.runLater(() -> showError("API authentication failed. Check your API key."));
			} catch (org.springframework.web.client.ResourceAccessException e) {
				Platform.runLater(() -> showError("Network error. Check your internet connection."));
			} catch (Exception e) {
				Platform.runLater(() -> showError("Error: " + e.getMessage()));
			}
		}).start();
	}
	
	private void displayWeather(Weather weather) {
		cityLabel.setText(weather.getCity());
		temperatureLabel.setText(String.format("%.1f°C", weather.getTemperature()));
		descriptionLabel.setText(weather.getDescription());
		humidityLabel.setText(String.format("💧 Humidity: %.0f%%", weather.getHumidity()));
		
		// Load weather icon
		try {
			String iconUrl = "https://openweathermap.org/img/wn/" + weather.getIcon() + "@2x.png";
			Image image = new Image(iconUrl, true);
			weatherIcon.setImage(image);
		} catch (Exception e) {
			System.err.println("Failed to load weather icon: " + e.getMessage());
		}
	}
	
	private void loadHistory() {
		new Thread(() -> {
			try {
				List<Weather> recentSearches = weatherRepository.findTop10ByOrderByIdDesc();
				Platform.runLater(() -> {
					historyListView.getItems().clear();
					for (Weather weather : recentSearches) {
						historyListView.getItems().add(weather.getCity());
					}
				});
			} catch (Exception e) {
				Platform.runLater(() -> showError("Failed to load history: " + e.getMessage()));
			}
		}).start();
	}
	
	private void clearHistory() {
		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
		alert.setTitle("Clear History");
		alert.setHeaderText("Delete all search history?");
		alert.setContentText("This action cannot be undone.");
		
		alert.showAndWait().ifPresent(response -> {
			if (response == ButtonType.OK) {
				new Thread(() -> {
					try {
						weatherRepository.deleteAll();
						Platform.runLater(() -> {
							loadHistory();
							showSuccess("✓ History cleared successfully!");
							clearWeatherDisplay();
						});
					} catch (Exception e) {
						Platform.runLater(() -> showError("Failed to clear history: " + e.getMessage()));
					}
				}).start();
			}
		});
	}
	
	private void clearWeatherDisplay() {
		cityLabel.setText("");
		temperatureLabel.setText("");
		descriptionLabel.setText("");
		humidityLabel.setText("");
		weatherIcon.setImage(null);
	}
	
	private void showSuccess(String message) {
		statusLabel.setText(message);
		statusLabel.setStyle("-fx-text-fill: #28a745; -fx-font-size: 12; -fx-font-weight: bold;");
	}
	
	private void showError(String message) {
		statusLabel.setText(message);
		statusLabel.setStyle("-fx-text-fill: #dc3545; -fx-font-size: 12; -fx-font-weight: bold;");
	}
	
	@Override
	public void stop() {
		// Close Spring context
		if (springContext != null) {
			springContext.close();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
