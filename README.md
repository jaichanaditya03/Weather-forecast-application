# 🌤️ Weather Forecast Application

A modern, feature-rich weather application built with **Spring Boot** and **MongoDB** that provides real-time weather information, personalized recommendations, and an interactive AI chatbot assistant.

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0-brightgreen?style=flat-square)
![MongoDB](https://img.shields.io/badge/MongoDB-6.0-green?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

---

## 📸 Application Screenshots

### 🏠 Homepage
![Homepage](screenshots/homepage.png)

### 🌦️ Weather Results with All Features
![Weather Results](screenshots/weather-results.png)

### 🤖 AI Chatbot Assistant
![Chatbot](screenshots/chatbot.png)

### 🌬️ Air Quality Index (AQI)
![Air Quality](screenshots/aqi.png)

### 📊 5-Day Forecast Chart
![Forecast Chart](screenshots/forecast-chart.png)

### 🌓 Dark Mode
![Dark Mode](screenshots/dark-mode.png)

### ⭐ Favorite Cities Comparison
![City Comparison](screenshots/city-comparison.png)

### 🎤 Voice Search Feature
![Voice Search](screenshots/voice-search.png)

---

## 🌟 Unique Features That Set This Application Apart

### 1. 🎤 Voice Search
- **Hands-free city lookup** using Web Speech API
- Simply click the microphone icon and speak the city name
- Perfect for mobile users and accessibility
- Supports multiple languages

### 2. 🤖 AI Chatbot Assistant (Rule-Based)
- **Natural language question answering**: Ask questions like:
  - "Is it good to go for a walk today?"
  - "Should I take an umbrella?"
  - "What should I wear?"
  - "Can I go swimming?"
- **Context-aware responses** based on current weather conditions
- **Personalized recommendations** for activities and clothing
- **Safety warnings** for extreme weather conditions
- Intelligent pattern matching with 50+ question types

### 3. 🎶 Weather-Based Mood Music
- **Automatic background music** that matches weather conditions:
  - Soothing rain sounds for rainy weather
  - Uplifting music for sunny days
  - Calm ambience for cloudy weather
  - Dramatic sounds for thunderstorms
- **Full playback controls** (play/pause, volume, mute)
- **Persistent settings** saved in browser
- Users can add their own royalty-free music files

### 4. 🌬️ Air Quality Index (AQI) Integration
- **Real-time air quality monitoring** using OpenWeather Air Pollution API
- **Color-coded AQI levels**: Good (Green), Fair (Yellow), Moderate (Orange), Poor (Red), Very Poor (Purple)
- **Detailed pollutant information**: PM2.5, PM10, NO₂, O₃, CO concentrations
- **Health recommendations** based on air quality levels
- **Visual progress bar** for easy understanding

### 5. 📍 Location Auto-Detection
- **One-click weather for your location** using browser geolocation
- No typing needed - just click "Detect My Location"
- Automatic coordinate-based weather fetching
- Works on mobile and desktop browsers

### 6. 📊 Interactive 5-Day Weather Forecast
- **Beautiful temperature charts** using Chart.js
- **Visual weather trends** with min/max temperatures
- **Daily weather summaries** with icons
- **Hover interactions** for detailed information
- Helps plan week ahead

### 7. ⭐ Favorite Cities Management
- **Save frequently searched cities** for quick access
- **Quick weather overview** for all favorites on homepage
- **Side-by-side comparison** of multiple cities
- **Temperature statistics**: Min, Max, Average across favorites
- Easy add/remove with one click

### 8. 📝 Natural Language Weather Summary
- **Human-readable descriptions** instead of raw data
- **Time-appropriate greetings** (Good morning/afternoon/evening)
- **Contextual recommendations** based on weather
- **Short and long summaries** for quick or detailed reading

### 9. 🌓 Dark Mode
- **Eye-friendly dark theme** for comfortable viewing
- **Automatic theme persistence** across sessions
- **Smooth transitions** between light and dark modes
- **Complete UI adaptation** including charts and cards

### 10. 🎨 Dynamic Weather Backgrounds
- **Animated weather effects**:
  - Falling rain droplets for rainy weather
  - Floating snowflakes for snow
  - Moving clouds for cloudy weather
  - Lightning flashes for thunderstorms
- **Immersive visual experience** that matches current conditions
- CSS-based animations for smooth performance

### 11. 👕 Personalized Clothing & Activity Recommendations
- **Smart clothing suggestions** based on temperature, humidity, and conditions
- **Activity recommendations**: Walking, swimming, biking, outdoor events
- **Multi-factor analysis**: Considers temperature + humidity + weather condition
- **Seasonal advice** with emoji indicators

### 12. 📜 Search History with Statistics
- **Complete search history** stored in MongoDB
- **Unique cities tracking** with counts
- **Click to re-search** any previous location
- **Delete history** option for privacy

---

## 🚀 Technologies Used

### Backend
- **Java 17** - Modern Java features
- **Spring Boot 3.0** - Application framework
- **Spring Data MongoDB** - Database integration
- **Maven** - Dependency management and build tool

### Frontend
- **Thymeleaf** - Server-side templating engine
- **HTML5 & CSS3** - Modern web standards
- **JavaScript (ES6+)** - Client-side interactivity
- **Chart.js** - Data visualization library
- **Web Speech API** - Voice recognition

### Database
- **MongoDB** - NoSQL database for weather data storage

### External APIs
- **OpenWeatherMap API** - Current weather and 5-day forecast
- **OpenWeather Air Pollution API** - Real-time air quality data

---

## 📋 Prerequisites

Before running this application, ensure you have:

- ✅ **Java 17** or higher installed ([Download](https://www.oracle.com/java/technologies/downloads/))
- ✅ **Maven 3.6+** installed ([Download](https://maven.apache.org/download.cgi))
- ✅ **MongoDB 6.0+** running locally or remotely ([Download](https://www.mongodb.com/try/download/community))
- ✅ **OpenWeatherMap API Key** ([Get Free API Key](https://openweathermap.org/api))

---

## ⚙️ Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/WeatherForecastApp.git
cd WeatherForecastApp
```

### 2. Configure MongoDB
Ensure MongoDB is running on your system:

**Windows:**
```bash
mongod
```

**Linux/Mac:**
```bash
sudo systemctl start mongod
# or
brew services start mongodb-community
```

### 3. Configure Application Properties

Create `application.properties` from the template:

**Windows:**
```bash
copy src\main\resources\application.properties.template src\main\resources\application.properties
```

**Linux/Mac:**
```bash
cp src/main/resources/application.properties.template src/main/resources/application.properties
```

Edit `src/main/resources/application.properties` and add your API key:

```properties
# OpenWeatherMap API Configuration
openweathermap.api.key=YOUR_API_KEY_HERE
```

**🔑 How to Get Your Free API Key:**
1. Visit [OpenWeatherMap](https://openweathermap.org/api)
2. Sign up for a free account
3. Go to API Keys section
4. Generate a new API key
5. Copy and paste it into `application.properties`

### 4. (Optional) Add Music Files

For the weather-based mood music feature, add MP3/WAV files to:
```
src/main/resources/static/music/
```

**Required file names:**
- `sunny.mp3` - For clear/sunny weather (uplifting music)
- `cloudy.mp3` - For cloudy weather (calm, peaceful music)
- `rain.mp3` - For rain/drizzle (soothing rain sounds)
- `thunderstorm.mp3` - For thunderstorms (thunder & heavy rain)
- `snow.mp3` - For snowy weather (peaceful winter ambience)
- `mist.mp3` or `fog.mp3` - For misty/foggy weather
- `windy.mp3` - For windy conditions
- `ambient.mp3` - Default fallback music

**Where to find royalty-free music:**
- [YouTube Audio Library](https://www.youtube.com/audiolibrary) - 100% free
- [Bensound](https://www.bensound.com/) - Free with attribution
- [Freesound.org](https://freesound.org/) - Free sound effects
- [Pixabay Music](https://pixabay.com/music/) - Free for commercial use

### 5. Build the Application
```bash
mvn clean install
```

### 6. Run the Application

**Option A: Using Maven**
```bash
mvn spring-boot:run
```

**Option B: Using JAR file**
```bash
java -jar target/WeatherForecastApp-0.0.1-SNAPSHOT.jar
```

### 7. Access the Application

Open your web browser and navigate to:
```
http://localhost:8080
```

---

## 🎯 How to Use the Application

### Basic Weather Search
1. **Enter a city name** in the search box (e.g., "London", "New York", "Tokyo")
2. **Click "Get Weather"** or press Enter
3. **View detailed weather information** including:
   - Current temperature and conditions
   - Humidity levels
   - Sunrise and sunset times
   - Natural language summary
   - 5-day forecast with interactive chart
   - Air quality index
   - Personalized recommendations

### Voice Search 🎤
1. Click the **microphone icon** in the search box
2. **Allow microphone access** when prompted by browser
3. **Speak the city name** clearly (e.g., "London", "Paris", "Mumbai")
4. The city name will automatically fill in the search box
5. Press Enter or click "Get Weather"

**Supported Browsers:** Chrome, Edge, Safari (iOS 14.5+), Opera

### Location Auto-Detection 📍
1. Click the **"📍 Detect My Location"** button
2. **Allow location access** when prompted by your browser
3. Weather for your current location will automatically load
4. Great for quick local weather checks

### AI Chatbot Assistant 🤖
1. After searching for a city, click the **🤖 chatbot icon** (bottom-left corner)
2. **Ask natural language questions** like:
   - "Is it good to go for a walk today?"
   - "Should I take an umbrella?"
   - "What should I wear?"
   - "Can I go swimming?"
   - "Is it safe to drive?"
   - "How's the weather?"
3. **Get instant intelligent answers** based on current weather conditions
4. **Use quick suggestions** for common questions
5. Close the chatbot by clicking the X or toggle icon

### Weather-Based Mood Music 🎶
1. Music player appears automatically on the weather results page
2. **Music matches the weather**:
   - Sunny: Uplifting, cheerful music
   - Rainy: Soothing rain sounds
   - Cloudy: Calm, peaceful ambience
   - Thunderstorm: Dramatic storm sounds
3. **Control playback**:
   - Play/Pause button
   - Volume slider
   - Mute/Unmute button
4. Settings are saved automatically

### Managing Favorite Cities ⭐
1. **Add to favorites:**
   - Search for a city
   - Click the "⭐ Add to Favorites" button on results page
2. **View favorites:**
   - See all favorite cities on the homepage
   - Quick weather overview for each favorite
3. **Compare cities:**
   - Click "Compare All →" button on homepage
   - View side-by-side weather comparison
   - See temperature statistics (min, max, average)
4. **Remove from favorites:**
   - Click the X button on any favorite city card

### View Search History 📜
1. Click **"View Full History →"** link on homepage
2. See all your previous weather searches
3. View statistics like unique cities count
4. Click any city to search again quickly

### Dark Mode Toggle 🌓
1. Click the **🌙 Dark Mode** button (top-right corner)
2. Theme automatically switches between light and dark
3. Preference is saved for future visits
4. All UI elements adapt to the theme

---

## 📁 Project Structure

```
WeatherForecastApp/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── WeatherForecastAppApplication.java   
│   │   │   ├── WeatherController.java               
│   │   │   ├── WeatherService.java                  
│   │   │   ├── WeatherChatbotService.java           
│   │   │   ├── WeatherSummaryService.java           
│   │   │   ├── Weather.java                         
│   │   │   ├── AirQuality.java                      
│   │   │   ├── ForecastDay.java                     
│   │   │   ├── ForecastResponse.java                
│   │   │   ├── WeatherAdvice.java                   
│   │   │   ├── FavoriteCity.java                    
│   │   │   ├── WeatherRepository.java               
│   │   │   └── FavoriteCityRepository.java          
│   │   └── resources/
│   │       ├── application.properties.template      
│   │       ├── templates/
│   │       │   ├── index.html                       
│   │       │   ├── weather-result.html              
│   │       │   ├── history.html                     
│   │       │   └── compare.html                     
│   │       └── static/
│   │           ├── weather-backgrounds.css          
│   │           └── music/                           
│   └── test/
│       └── java/com/example/demo/                   
├── screenshots/                                     
├── pom.xml                                          
├── .gitignore                                       
├── LICENSE                                           
└── README.md                                         
```

---

## 🔐 Security & Privacy

### API Key Protection
⚠️ **Important:** Your API key is sensitive and should NEVER be committed to GitHub!

- ✅ `application.properties` is in `.gitignore` (your actual API key is safe)
- ✅ `application.properties.template` is provided for new users
- ✅ Users must create their own `application.properties` with their API key

### Data Storage
- Weather searches are stored in MongoDB locally
- No personal information is collected
- Search history can be deleted anytime
- Music preferences stored in browser localStorage only

### Browser Permissions
- **Microphone:** Required for voice search (optional feature)
- **Location:** Required for auto-detection (optional feature)
- **LocalStorage:** Used for dark mode and music settings

---

## 🎨 Features Breakdown

### Weather Information Display
- ✅ Current temperature in Celsius
- ✅ Weather description with icons
- ✅ Humidity percentage
- ✅ Sunrise and sunset times
- ✅ Natural language weather summary
- ✅ 5-day forecast with charts
- ✅ Air quality index with pollutants

### Personalized Recommendations
- ✅ Clothing suggestions based on temperature
- ✅ Activity recommendations (walking, swimming, biking, etc.)
- ✅ Safety warnings for extreme weather
- ✅ Time-based advice (morning vs evening)

### Interactive Features
- ✅ Autocomplete city search
- ✅ Voice-enabled search
- ✅ One-click location detection
- ✅ AI chatbot for questions
- ✅ Favorite cities management
- ✅ City comparison tool
- ✅ Search history tracking
- ✅ Dark mode toggle

### Visual Enhancements
- ✅ Animated weather backgrounds
- ✅ Color-coded AQI indicators
- ✅ Interactive temperature charts
- ✅ Smooth transitions and animations
- ✅ Responsive design for all devices
- ✅ Modern gradient UI

---

## 🤖 AI Chatbot Capabilities

The rule-based chatbot can answer questions about:

### Activity Questions
- Walking, jogging, running
- Swimming, beach activities
- Biking, cycling
- Driving conditions
- Flying/flight delays
- Outdoor events, picnics

### Weather Conditions
- Rain predictions
- Temperature inquiries
- Wind conditions
- Humidity levels
- Sunny/clear weather
- Cold/hot weather

### Clothing Advice
- What to wear
- Jacket/coat necessity
- Umbrella recommendations
- Shorts/T-shirt suitability

### General Queries
- Weather descriptions
- Good day assessment
- Sunrise/sunset times
- Overall weather quality

**Example Questions:**
- "Is it good to go for a walk today?"
- "Will it rain tomorrow?"
- "What should I wear?"
- "Can I go swimming?"
- "Is it safe to drive in this weather?"
- "How's the weather looking?"

---

## 🌍 Browser Compatibility

### Fully Supported
- ✅ Google Chrome (Desktop & Mobile)
- ✅ Microsoft Edge (Chromium-based)
- ✅ Safari (Desktop & Mobile iOS 14.5+)
- ✅ Opera
- ✅ Samsung Internet


---

## 📊 API Rate Limits

### OpenWeatherMap Free Tier
- **60 calls per minute**
- **1,000,000 calls per month**
- Sufficient for personal projects and small applications
- Consider upgrading for high-traffic production use

---

## 🐛 Troubleshooting

### Application won't start
1. **Check Java version:** `java -version` (Must be 17+)
2. **Check MongoDB:** Ensure MongoDB is running on localhost:27017
3. **Check application.properties:** Verify API key is set correctly

### Weather data not loading
1. **Verify API key:** Check if key is valid on OpenWeatherMap
2. **Check internet connection**
3. **Check browser console** for error messages
4. **Verify city name spelling**

### Voice search not working
1. **Browser support:** Use Chrome, Edge, or Safari
2. **Microphone permission:** Allow microphone access when prompted
3. **Check microphone:** Test microphone in system settings
4. **HTTPS required:** Voice API requires secure connection (localhost works)

### Music not playing
1. **Add music files:** Check if MP3 files exist in `/static/music/`
2. **File names:** Verify filenames match exactly (case-sensitive)
3. **Browser autoplay:** Click play button if autoplay is blocked
4. **Volume:** Check volume slider and mute button

### Chatbot not responding
1. **Weather data:** Ensure weather is loaded first
2. **Check console:** Look for JavaScript errors
3. **Refresh page:** Try reloading the page

---

## 🔮 Future Enhancements

Potential features for future versions:

- [ ] **Weather Alerts:** Push notifications for severe weather
- [ ] **Multi-language Support:** Internationalization for global users
- [ ] **Weather Radar Maps:** Visual precipitation and cloud coverage
- [ ] **Historical Weather Data:** View past weather patterns
- [ ] **Weather Widgets:** Embeddable widgets for other websites
- [ ] **Mobile App:** Native iOS and Android applications
- [ ] **Social Sharing:** Share weather with friends
- [ ] **Weather-based Activity Planner:** Suggest activities based on forecast
- [ ] **Advanced AI:** Machine learning for better predictions
- [ ] **Weather Comparison:** Compare current weather with historical averages

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork the repository**
2. **Create a feature branch:** `git checkout -b feature/AmazingFeature`
3. **Commit your changes:** `git commit -m 'Add some AmazingFeature'`
4. **Push to the branch:** `git push origin feature/AmazingFeature`
5. **Open a Pull Request**

### Development Guidelines
- Follow Java naming conventions
- Write meaningful commit messages
- Add comments for complex logic
- Test thoroughly before submitting PR
- Update documentation for new features

---

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

You are free to:
- ✅ Use this project for personal or commercial purposes
- ✅ Modify and adapt the code
- ✅ Distribute copies
- ✅ Include in proprietary software

**Attribution appreciated but not required!**

---

## 🙏 Acknowledgments

- **OpenWeatherMap** - For providing comprehensive weather and air quality APIs
- **MongoDB** - For the robust NoSQL database platform
- **Spring Boot** - For the excellent Java framework
- **Chart.js** - For beautiful and interactive charts
- **Web Speech API** - For enabling voice recognition
- **Thymeleaf** - For powerful server-side templating
- **Font Awesome Community** - For inspiration (using emoji alternatives)

---

## ⭐ Show Your Support

If you found this project useful or interesting:

- ⭐ **Star this repository** on GitHub
- 🍴 **Fork it** to create your own version
- 📢 **Share it** with your friends and colleagues
- 🐛 **Report bugs** to help improve it
- 💡 **Suggest features** for future versions

---

## 📈 Project Stats

- **Languages:** Java, JavaScript, HTML, CSS
- **Framework:** Spring Boot 3.0
- **Database:** MongoDB
- **Lines of Code:** ~5000+
- **Features:** 12+ unique features
- **APIs:** OpenWeatherMap (Weather + Air Pollution)

---

## 🎓 Learning Resources

If you want to learn more about the technologies used:

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [MongoDB Java Driver](https://mongodb.github.io/mongo-java-driver/)
- [Thymeleaf Tutorial](https://www.thymeleaf.org/doc/tutorials/3.0/usingthymeleaf.html)
- [Chart.js Documentation](https://www.chartjs.org/docs/latest/)
- [Web Speech API Guide](https://developer.mozilla.org/en-US/docs/Web/API/Web_Speech_API)
- [OpenWeatherMap API Docs](https://openweathermap.org/api)

---

<div align="center">

### 🌤️ Happy Weather Tracking! 🌤️

**Made with ❤️, ☕, and Java**

⭐ **Star this repo if you like it!** ⭐

---

</div>
