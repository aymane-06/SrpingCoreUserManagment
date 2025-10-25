# SpringUserManagmentSys - README

## Description
Ce projet est une application de gestion d'utilisateurs basée sur le framework Spring (hors Spring Boot). Il utilise les modules Spring Core, Spring Data JPA et Spring MVC pour offrir une architecture modulaire, testable et maintenable.

---

## 1. Étapes de configuration

### 1.1 Spring Core (IoC, Beans, Injection, Configuration)
- **IoC (Inversion of Control)** : Spring gère l'instanciation et l'injection des dépendances via le conteneur IoC.
- **Beans** : Les classes annotées avec `@Component`, `@Service`, `@Repository`, ou déclarées dans les fichiers de configuration XML/Java, sont détectées et gérées comme beans Spring.
- **Injection** : Les dépendances sont injectées via le constructeur ou l'annotation `@Autowired`.
- **Configuration** :
  - Les beans et la configuration sont définis dans des classes annotées `@Configuration` ou dans le fichier `application.properties`.
  - Exemple :
    ```java
    @Service
    public class UserService {
        private final UserRepository userRepository;
        public UserService(UserRepository userRepository) {
            this.userRepository = userRepository;
        }
    }
    ```

### 1.2 Spring Data JPA (Persistance, Transactions)
- **Persistance** :
  - Les entités sont annotées avec `@Entity` et mappées à des tables de la base de données.
  - Les repositories étendent `JpaRepository` pour fournir des opérations CRUD sans implémentation explicite.
  - Exemple :
    ```java
    @Entity
    public class User { ... }
    
    public interface UserRepository extends JpaRepository<User, UUID> {
        Optional<User> findByEmail(String email);
    }
    ```
- **Transactions** :
  - Les méthodes de service peuvent être annotées avec `@Transactional` pour garantir l'intégrité des opérations.

### 1.3 Spring MVC (Contrôleurs, DispatcherServlet, WebAppInitializer)
- **Contrôleurs** :
  - Les classes annotées `@RestController` ou `@Controller` gèrent les requêtes HTTP et renvoient des réponses JSON ou des vues.
  - Exemple :
    ```java
    @RestController
    @RequestMapping("/api")
    public class UserController {
        ...
    }
    ```
- **DispatcherServlet** :
  - Cœur du module Spring MVC, il reçoit toutes les requêtes HTTP, les achemine vers le contrôleur approprié, et gère la réponse.
  - Configuré dans `web.xml` ou via une classe Java qui implémente `WebApplicationInitializer`.
- **WebAppInitializer** :
  - Permet de configurer le contexte Spring et le DispatcherServlet sans fichier XML.
  - Exemple :
    ```java
    public class WebAppInitializer implements WebApplicationInitializer {
        @Override
        public void onStartup(ServletContext servletContext) {
            AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
            context.register(AppConfig.class);
            ServletRegistration.Dynamic dispatcher = servletContext.addServlet("dispatcher", new DispatcherServlet(context));
            dispatcher.setLoadOnStartup(1);
            dispatcher.addMapping("/");
        }
    }
    ```

---

## 2. Lancement de l'application
- Démarrez la base de données (PostgreSQL, MySQL, etc.)
- Configurez les accès dans `application.properties`
- Déployez le projet sur un serveur Tomcat ou Jetty
- Accédez aux endpoints REST via `/api/...`

---

## 3. Technologies principales
- Java 17+
- Spring Core
- Spring Data JPA
- Spring MVC
- Tomcat (ou autre servlet container)
- PostgreSQL (ou autre SGBD compatible JPA)

---

Pour toute question, consultez le code source ou la documentation officielle de Spring.
