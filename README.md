# EBelgeSpringService | Turkish E-Document Microservice

> 🇹🇷 Türkçe | 🇬🇧 English | Spring Boot 3.2.5 | Java 17 | PostgreSQL | GİB Integration

---

## 🇹🇷 Türkçe

### Proje Özeti

**EBelgeSpringService**, Türk e-belge standartları (e-fatura, e-irsaliye, e-arşiv) için geliştirilmiş production-ready bir mikro servistir. GİB entegrasyonu, XML dijital imza doğrulama, XSLT dönüşümleri ve modern Spring Boot mimarisi ile tasarlanmıştır.

### Kullanım Senaryoları

- e-Fatura oluşturma, gönderme ve sorgulama
- e-İrsaliye ve e-Arşiv belge yönetimi
- GİB entegrasyonu ile otomatik belge iletimi
- XML dijital imza doğrulama
- XSLT ile belge dönüşümleri

### Kullanılan Teknolojiler

| Teknoloji | Amaç | Sürüm |
|-----------|------|-------|
| Spring Boot | Çekirdek framework | 3.2.5 |
| Java | Programlama dili | 17 (LTS) |
| Spring Data JPA | Veritabanı katmanı | - |
| PostgreSQL | İlişkisel veritabanı | 15 |
| Flyway | Veritabanı migration | - |
| Apache Santuario | XML dijital imza | 3.0.3 |
| XSLT Transformer | XML şema dönüşümleri | JDK 17 |
| Spring Security + JWT | Kimlik doğrulama | - |
| SpringDoc OpenAPI | API dokümantasyonu | 2.5.0 |
| Resilience4j | Circuit breaker & retry | 3.1.1 |
| Docker + Compose | Konteynerleştirme | - |
| Prometheus + Grafana | Monitoring | - |
| Keycloak | Identity provider | 24.0 |
| GitHub Actions | CI/CD pipeline | - |

### Proje Yapısı

```
EBelgeSpringService/
│   .gitignore
│   docker-compose.yml
│   Dockerfile
│   LICENSE
│   pom.xml
│   prometheus.yml
│   README.md
│
├───.github/
│   └───workflows/
│           ci.yml                     # CI/CD pipeline
│
└───src/
    ├───main/
    │   ├───java/
    │   │   └───com/ebelge/service/
    │   │       │   EBelgeSpringServiceApplication.java
    │   │       │
    │   │       ├───config/            # Konfigürasyon sınıfları
    │   │       │       GlobalExceptionHandler.java
    │   │       │       JwtSecurityConfig.java
    │   │       │       SecurityConfig.java
    │   │       │
    │   │       ├───controller/        # REST endpoint'leri
    │   │       │       EArsivController.java
    │   │       │       EFaturaController.java
    │   │       │       EIrsaliyeController.java
    │   │       │
    │   │       ├───entity/            # JPA entity'leri
    │   │       │       EBelgeDocument.java
    │   │       │
    │   │       ├───gib/               # GİB entegrasyonu
    │   │       │       GibClient.java
    │   │       │       GibSoapClient.java
    │   │       │       GibSubmissionException.java
    │   │       │
    │   │       ├───repository/        # Veri erişim katmanı
    │   │       │       EBelgeDocumentRepository.java
    │   │       │
    │   │       ├───service/           # İş mantığı
    │   │       │       EBelgeService.java
    │   │       │
    │   │       ├───signature/         # Dijital imza
    │   │       │       DigitalSignatureValidator.java
    │   │       │
    │   │       ├───transformation/    # XSLT dönüşüm
    │   │       │       XsltTransformer.java
    │   │       │
    │   │       └───util/              # Yardımcı sınıflar
    │   │               CertificateUtils.java
    │   │               JwtUtils.java
    │   │
    │   └───resources/
    │       │   application.yml
    │       │   efatura.xslt
    │       │   logback-spring.xml
    │       │
    │       └───db/migration/
    │               V1__init_ebelge_documents.sql
    │
    └───test/                          # Test katmanı
        └───java/.../service/
                DigitalSignatureValidatorTest.java
                EBelgeServiceTest.java
                GibClientTest.java
                GibSoapClientTest.java
```

### Özellikler

| Özellik | Açıklama |
|---------|----------|
| ✅ **e-Fatura Desteği** | GİB standartlarına uygun fatura oluşturma ve gönderme |
| ✅ **e-İrsaliye Desteği** | İrsaliye belgesi yönetimi |
| ✅ **e-Arşiv Desteği** | Arşiv belgesi işlemleri |
| ✅ **Dijital İmza** | Apache Santuario ile XML imza doğrulama |
| ✅ **XSLT Dönüşüm** | Resmi Türk e-belge şemaları için dönüşüm |
| ✅ **GİB SOAP Entegrasyonu** | Gerçek GİB servislerine bağlantı |
| ✅ **JWT + Refresh Token** | Modern API güvenliği |
| ✅ **Circuit Breaker** | Resilience4j ile hata yönetimi |
| ✅ **CI/CD Pipeline** | GitHub Actions ile otomatik test ve build |
| ✅ **Docker Desteği** | Tek komutla ayağa kaldırma |
| ✅ **Monitoring** | Prometheus + Grafana ile izleme |
| ✅ **API Dokümantasyonu** | OpenAPI (Swagger) entegrasyonu |

### Hızlı Başlangıç

#### 1. Projeyi Klonla

```bash
git clone https://github.com/omertarikbayir/EBelgeSpringService.git
cd EBelgeSpringService
```

#### 2. Maven ile Derle

```bash
mvn clean install
```

#### 3. Uygulamayı Çalıştır

**Yerel geliştirme:**
```bash
mvn spring-boot:run
```

**Docker ile:**
```bash
docker-compose up --build
```

#### 4. API'ye Eriş

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Actuator: `http://localhost:8080/actuator/health`
- Prometheus: `http://localhost:9090`
- Grafana: `http://localhost:3000`

### API Endpoint'leri (Örnek)

| Metot | Endpoint | Açıklama |
|-------|----------|----------|
| POST | `/api/efatura/send` | e-Fatura gönder |
| GET | `/api/efatura/{id}` | Fatura sorgula |
| POST | `/api/earsiv/create` | e-Arşiv oluştur |
| POST | `/api/eirsaliye/send` | e-İrsaliye gönder |
| POST | `/api/auth/login` | JWT token al |
| POST | `/api/auth/refresh` | Token yenile |

### Testleri Çalıştırma

```bash
mvn test
```

### Kullanım Örneği (Java)

```java
// GİB entegrasyonu ile e-Fatura gönderme
@Service
public class EFaturaService {
    
    @Autowired
    private GibSoapClient gibClient;
    
    @Autowired
    private DigitalSignatureValidator signatureValidator;
    
    public SendInvoiceResponse sendInvoice(InvoiceDto invoice) {
        // XML oluştur
        String xmlContent = generateUBLXml(invoice);
        
        // Dijital imzayı doğrula
        boolean isValid = signatureValidator.validate(xmlContent);
        if (!isValid) {
            throw new SignatureValidationException("Geçersiz dijital imza");
        }
        
        // GİB'e gönder
        return gibClient.submitInvoice(xmlContent);
    }
}
```

---

## 🇬🇧 English

### Project Summary

**EBelgeSpringService** is a production-ready microservice developed for Turkish e-document standards (e-Invoice, e-Dispatch, e-Archive). It features GİB integration, XML digital signature validation, XSLT transformations, and modern Spring Boot architecture.

### Use Cases

- e-Invoice creation, submission and query
- e-Dispatch and e-Archive document management
- Automated document submission via GİB integration
- XML digital signature validation
- XSLT-based document transformations

### Technologies Used

| Technology | Purpose | Version |
|------------|---------|---------|
| Spring Boot | Core framework | 3.2.5 |
| Java | Programming language | 17 (LTS) |
| Spring Data JPA | Database layer | - |
| PostgreSQL | Database | 15 |
| Flyway | Database migration | - |
| Apache Santuario | XML digital signature | 3.0.3 |
| XSLT Transformer | XML transformations | JDK 17 |
| Spring Security + JWT | Authentication | - |
| Resilience4j | Circuit breaker & retry | 3.1.1 |
| Docker + Compose | Containerization | - |
| Prometheus + Grafana | Monitoring | - |
| GitHub Actions | CI/CD pipeline | - |

### Project Structure

```
EBelgeSpringService/
├── .github/workflows/ci.yml
├── src/
│   ├── main/
│   │   ├── java/com/ebelge/service/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── gib/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── signature/
│   │   │   ├── transformation/
│   │   │   └── util/
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── efatura.xslt
│   │       └── db/migration/
│   └── test/
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

### Features

| Feature | Description |
|---------|-------------|
| ✅ **e-Invoice Support** | GİB-compliant invoice creation and submission |
| ✅ **e-Dispatch Support** | Dispatch document management |
| ✅ **e-Archive Support** | Archive document operations |
| ✅ **Digital Signature** | XML signature validation with Apache Santuario |
| ✅ **XSLT Transformation** | Official Turkish e-document schema transformations |
| ✅ **GİB SOAP Integration** | Connection to real GİB services |
| ✅ **JWT + Refresh Token** | Modern API security |
| ✅ **CI/CD Pipeline** | Automated testing and building with GitHub Actions |
| ✅ **Docker Support** | One-command startup |
| ✅ **Monitoring** | Prometheus + Grafana integration |

### Quick Start

```bash
# Clone repository
git clone https://github.com/omertarikbayir/EBelgeSpringService.git
cd EBelgeSpringService

# Build with Maven
mvn clean install

# Run with Docker
docker-compose up --build

# Run tests
mvn test
```

### API Endpoints (Example)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/efatura/send` | Send e-Invoice |
| GET | `/api/efatura/{id}` | Query invoice |
| POST | `/api/earsiv/create` | Create e-Archive |
| POST | `/api/eirsaliye/send` | Send e-Dispatch |
| POST | `/api/auth/login` | Get JWT token |

---

## 📝 Notlar | Notes

- Bu proje **production-ready** seviyesinde tasarlanmıştır | This project is designed as **production-ready**
- GİB entegrasyonu için **gerçek sertifikalar ve keystore** gereklidir | Real certificates and keystore required for GİB integration
- Production ortamında **Keycloak** kullanılması önerilir | Keycloak recommended for production

---

## 📄 Lisans | License

MIT License - detaylar için [LICENSE](LICENSE) dosyasına bakın | See [LICENSE](LICENSE) file for details.

---

**Ready for production use in Turkish e-document pipelines.**  
**Türk e-belge işlem hatlarında üretim kullanımına hazır.**