# Selenium Authentication Tests

Bu proje, **Selenium WebDriver** kullanılarak bir web uygulamasında  
**login ve logout (authentication)** süreçlerinin otomatik olarak test edilmesi amacıyla geliştirilmiştir.

Proje, doğru kullanıcı bilgileriyle giriş yapıldığını ve logout sonrası tekrar login sayfasına dönüldüğünü doğrular.

---

## 🧪 Test Senaryosu

1. Login sayfası açılır
2. Geçerli email ve şifre bilgileri girilir
3. Login işleminin başarılı olduğu doğrulanır
4. Logout butonuna tıklanır
5. Kullanıcının tekrar login sayfasına yönlendirildiği kontrol edilir

---

## 🛠 Kullanılan Teknolojiler

- Java 17
- Selenium WebDriver
- TestNG
- WebDriverManager
- Maven

---

## 📁 Proje Yapısı

```text
src
 └── test
     └── java
         └── com.baris.auth
             └── AppTest.java
