# i2i-Academy-RESTfulAPIDesign&Swagger

Katmanlı Spring Boot RESTful uygulaması. Oracle XE veritabanı ile Customer CRUD işlemleri ve Swagger UI dokümantasyonu sağlar.

## Özellikler

- **Katmanlı mimari:** Controller → Service → Repository
- **Oracle XE** entegrasyonu (Flyway migration ile `customers` tablosu)
- **DTO kullanımı:** Entity'ler API'de doğrudan expose edilmez
- **Swagger UI:** `springdoc-openapi-starter-webmvc-ui` ile OpenAPI dokümantasyonu

## Gereksinimler

- Java 17+
- Oracle Database XE container (port 1521)
- Maven (veya Maven Wrapper)

## Oracle Veritabanını Başlatma

Önceden yapılandırılmış Oracle XE container'ınız çalışıyor olmalıdır:

```bash
docker start oracle-free-db
```

Veya docker-compose ile:

```bash
docker-compose up -d oracle-db
```

## Uygulamayı Çalıştırma

```bash
./mvnw spring-boot:run
```

Windows:

```cmd
mvnw.cmd spring-boot:run
```

## API Endpoints

| Method | Endpoint | Açıklama |
|--------|----------|----------|
| POST | `/api/customers` | Yeni müşteri oluştur |
| GET | `/api/customers/{id}` | ID ile müşteri getir |
| GET | `/api/customers` | Tüm müşterileri listele |
| PUT | `/api/customers/{id}` | Müşteri güncelle |
| DELETE | `/api/customers/{id}` | Müşteri sil |

## Swagger UI

Uygulama çalıştıktan sonra:

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

## Örnek İstek

```json
POST /api/customers
{
  "firstName": "Ali",
  "lastName": "Kocer",
  "email": "ali.kocer@example.com",
  "phone": "+905551234567"
}
```

## Yapılandırma

`application.properties` dosyasında Oracle bağlantı bilgileri:

| Özellik | Varsayılan |
|---------|------------|
| URL | `jdbc:oracle:thin:@localhost:1521/FREEPDB1` |
| Username | `system` |
| Password | `Oracle123` |
| Port | `8080` |

Ortam değişkenleri ile override edilebilir: `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`
