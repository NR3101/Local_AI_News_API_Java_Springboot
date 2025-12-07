# AI News App

A Spring Boot application that fetches news from News API and generates summaries using Ollama's Mistral model. The app provides both JSON and HTML rendered responses with intelligent caching.

## Features

- 📰 Fetches top headlines from News API
- 🤖 Generates AI-powered summaries using Ollama (Mistral 7B model)
- 🎨 Dual response formats: JSON and styled HTML
- ⚡ Smart caching with 10-minute TTL (separate caches for JSON and HTML)
- 🔄 RESTful API endpoints

## Prerequisites

- Java 25
- Maven 3.9+
- [Ollama](https://ollama.ai/) installed and running locally
- Mistral 7B model pulled in Ollama: `ollama pull mistral:7b`
- News API key from [newsapi.org](https://newsapi.org/)

## Setup

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd ai-news-app
   ```

2. **Configure application properties**
   
   Copy the example properties file:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```

   Edit `src/main/resources/application.properties` and add your News API key:
   ```properties
   news.api.key=YOUR_ACTUAL_NEWS_API_KEY
   ```

3. **Ensure Ollama is running**
   ```bash
   # Start Ollama service (if not already running)
   ollama serve
   
   # In another terminal, pull Mistral model
   ollama pull mistral:7b
   ```

4. **Build the project**
   ```bash
   ./mvnw clean install
   ```

5. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Get News Brief (JSON)
```bash
GET /api/v1/news-brief/general-brief
```

**Response:**
```json
{
  "summary": "OVERVIEW:\n...\n\n1. POLITICS\n   • ...\n   • ...",
  "createdAt": "2024-12-07T10:30:00"
}
```

### Get News Brief (HTML Render)
```bash
GET /api/v1/news-brief/general-brief/render
```

Open in browser: `http://localhost:8080/api/v1/news-brief/general-brief/render`

Returns a styled HTML page with:
- Gradient header
- Overview section
- Numbered topic sections with bullet points
- Modern, clean design

## Caching

- Cache duration: **10 minutes** (configurable in `CacheConfig.java`)
- Separate caches for JSON and HTML responses
- Uses Caffeine cache implementation

To change cache duration, edit `src/main/java/com/neeraj/ainewsapp/config/CacheConfig.java`:
```java
.expireAfterWrite(10, TimeUnit.MINUTES) // Change 10 to desired minutes
```

## Project Structure

```
ai-news-app/
├── src/
│   ├── main/
│   │   ├── java/com/neeraj/ainewsapp/
│   │   │   ├── client/           # API clients (NewsAPI, Ollama)
│   │   │   ├── config/           # Spring configuration
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── dto/              # Data Transfer Objects
│   │   │   └── service/          # Business logic
│   │   └── resources/
│   │       └── application.properties  # Configuration (gitignored)
│   └── test/
├── pom.xml
└── README.md
```

## Technologies Used

- **Spring Boot 4.0.0** - Application framework
- **Caffeine** - High-performance caching
- **Lombok** - Reduce boilerplate code
- **Jackson** - JSON processing
- **News API** - News data source
- **Ollama (Mistral 7B)** - AI text generation

## Configuration

Key configuration properties:

| Property | Description | Default |
|----------|-------------|---------|
| `news.api.key` | Your News API key | Required |
| `news.api.default.country` | Country code for news | `us` |
| `ollama.base.url` | Ollama API endpoint | `http://localhost:11434/api/generate` |
| `ollama.mistral.model` | Ollama model name | `mistral:7b` |

## Troubleshooting

### Ollama Connection Error
- Ensure Ollama is running: `ollama serve`
- Verify the model is pulled: `ollama list`

### News API Error
- Check your API key is valid
- Verify you haven't exceeded the free tier limit (100 requests/day)

### Cache Not Working
- Ensure `@EnableCaching` is present in `AiNewsAppApplication.java`
- Check Caffeine dependency is in `pom.xml`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

## License

This project is for educational purposes.

## Acknowledgments

- [News API](https://newsapi.org/) for providing news data
- [Ollama](https://ollama.ai/) for local AI model inference
- [Spring Boot](https://spring.io/projects/spring-boot) team

