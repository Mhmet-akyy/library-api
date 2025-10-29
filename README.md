# Library API (Spring Boot + PostgreSQL)

Çalıştırma:
1. PostgreSQL'de `librarydb` oluşturun ve `application.yml` kullanıcı/parolayı uyarlayın.
2. Projeyi derleyin/çalıştırın: `mvn spring-boot:run`
3. Swagger UI: `http://localhost:8080/swagger-ui/index.html`

| HTTP | URI | Açıklama | İstek | Yanıt | Status |
|---|---|---|---|---|---|
| GET | /api/v1/categories | Kategori listesi | - | List<Category> | 200 |
| POST | /api/v1/categories | Kategori oluştur | CategoryRequest | Category | 201 |
| DELETE | /api/v1/categories/{id} | Kategori sil | id | String | 200/400 |
| GET | /api/v1/publishers | Yayınevi listesi (adres yok) | - | List<PublisherResponse> | 200 |
| GET | /api/v1/publishers/{id} | Yayınevi detay (adres var) | id | PublisherDetailResponse | 200/404 |
| POST | /api/v1/borrowings | Ödünç ver | BorrowingCreateRequest | BorrowingResponse | 201/400 |
| PATCH | /api/v1/borrowings/{id} | Ödünç kaydı güncelle | BorrowingUpdateRequest | BorrowingResponse | 200/404 |
