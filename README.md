# Hoop Soframda - Restoran Yönetim API 🍽️

Bu proje, bir restoranın menü ve ürün yönetimini sağlamak amacıyla geliştirilmiş, Spring Boot tabanlı güvenli bir RESTful API uygulamasıdır. Rol tabanlı erişim kontrolü (RBAC) ile yönetici ve müşteri yetkileri ayrıştırılmıştır.

## 🚀 Kullanılan Teknolojiler

* **Java 17**
* **Spring Boot 3.2.5**
* **Spring Data JPA** (Veritabanı işlemleri ve Derived Query Methods)
* **Spring Security** (Rol tabanlı erişim kontrolü - RBAC)
* **Spring Validation** (DTO doğrulama)
* **H2 Database** (In-memory veritabanı)
* **Lombok** (Boilerplate kod azaltımı)
* **Maven** (Proje yönetim aracı)

## 🏗️ Mimari Yapı

Proje, çok katmanlı mimari (Multi-Tier Architecture) prensiplerine uygun olarak geliştirilmiştir:
* **Controller:** Dışarıdan gelen HTTP isteklerini karşılar.
* **Service:** İş mantığını barındırır.
* **Repository:** CRUD işlemleri ve özel veritabanı sorgularını yürütür.
* **Entity:** Veritabanı tablolarını temsil eder.
* **DTO:** İstemci ile sunucu arasındaki veri transferini ve doğrulamayı (Validation) sağlar.
* **Exception:** Global hata yönetimini üstlenir.

## 🔐 Güvenlik ve Yetkilendirme (RBAC)

API uç noktaları Spring Security ile korunmaktadır:
* `GET /products/**`: **USER** ve **ADMIN** rollerine açıktır (Menü görüntüleme).
* `POST, PUT, DELETE /products/**`: Sadece **ADMIN** rolüne açıktır (Ürün ekleme, silme, güncelleme).

## 🛠️ Kurulum ve Çalıştırma

Projeyi yerel ortamınızda çalıştırmak için aşağıdaki adımları izleyebilirsiniz:

1.  **Projeyi Klonlayın:**
    ```bash
git clone https://github.com/Zubeydekolasali/hoop_soframda.git
    ```

2.  **Projeyi Derleyin:**
    ```bash
    ./mvnw clean install
    ```

3.  **Uygulamayı Başlatın:**
    ```bash
    ./mvnw spring-boot:run
    ```

Uygulama varsayılan olarak `http://localhost:8080` portunda çalışacaktır.
H2 Veritabanı konsoluna `http://localhost:8080/h2-console` adresinden erişebilirsiniz.
📝 API Endpointleri
GET /products: Tüm ürünleri listeler.

POST /products: Yeni ürün ekler (Admin yetkisi gerekir).

DELETE /products/{id}: Ürün siler (Admin yetkisi gerekir).

POST /orders: Sipariş oluşturur (Müşteri/Admin yetkisi).

