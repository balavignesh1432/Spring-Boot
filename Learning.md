Spring: Framework
Umbrella of Projects - Spring Boot, Spring Security, Spring Data, etc.

Layers of Typical Application:
Client - Browser/Mobile Application
Controller - Handles requests from Clients
Service - Contains the Business Logic
Repository - Handles communication with DB
DB - Actual Database storing data

In Java C,S,R are all Classes. So to access, you need Objects. But with IoC principle, somebody takes care of this Object Creation relieving Developers of managing lifecycle of objects.
IoC = Inversion of Control.
Technique/Implementation for IoC is Dependency Injection.
Every time Object is needed ask Spring which injects Objects, just mention the reference.

Constructor Injection: Set the reference with Object in Constructor. 
Setter Injection: Set the reference with Object in Setter Method.
Field Injection: Set the reference with Object in the field declaration.

Spring Creates objects inside the IoC Container of JVM.

Spring Boot: Opinionated Framework
Without it you need to:
Need configuration to tell Spring which classes to create objects. 
Need Tomcat installed and set up for creating web server.

Build Tools: Maven or Gradle

start.spring.io - Website to set up spring project
Or use Spring Initializr in VS Code
Configure project name, language, version, build tool, war (External Tom cat Server) / jar (Inbuilt Tomcat Server), add dependencies.
Download the project setup and open in IDE.

To indicate Spring, that it has to manage the object, use @Container annotation above the class. Now it becomes managed Bean. 

SpringApplication.run() - Runs the IOC Container
Returns the ApplicationContext, which can be assigned
Use the getBean method of Application Context to get the instantiated object of the Component, specify the Classname.class as the argument.

Alternatively use @Autowired annotation, Use above field, setter, or constructor(Optional).

If base class is the type in autowired annotation, and multiple implementations exists, use @Primary annotation above the class whose object is needed. Or use Qualifier Annotation with Autowired and specify
the instance name (lowercase) in the argument.

If using Spring without Spring Boot, have to create configuration file (XML), and list the Beans there.

For Web applications, apps are translated to Servlets which are run by TomCat.

Use Spring Boot DevTools dependency for Live Reload.

@RestController annotation to mark the class as Controller Class
@RequestMapping("") annotation above methods for routing requests.
By default it is GET Request
Use @GetMapping, @PostMapping, @PutMapping, @DeleteMapping accordingly.
You can have multiple controllers.
Inherently there is a Front Controller, which then sends the request to appropriate contoller as it knows all request mappings.


Organise data under model package
Services under service package
Controllers under contoller package

Go to mvn for dependencies. Add dependency in pom.xml file. Keep scope as runtime. And Reload the changes.

Use lombok dependency, to avoid writing getter and setters for private members. Use the annotation @Data above the data class.

jackson library is responsible for converting Java object to JSON and Vice Versa incluced in Spring Web.
Use "path/{id}", for routing with url params.
Use @Pathvariable annotation in argument of Controller to match argument with url params.

ORM: (Object Relational Mapping)
Class Name <=> Table Name
Class Attributes <=> Column Names
Object <=> Row in Table
ORM Operations <=> SQL Query

ORM Tools: Hibernate
JPA (Java Persistence API) is the standard which is followed by ORM Tools.
DB: H2 (In Memory), Postgres, MySQL
Module in Spring is Spring Data JPA.

Repository layer deals with this. We need Connector with DB.

Mention the url and Driver class name in properties file. (mem indicates in memory DB)
spring.datasource.url=jdbc:h2:mem:DBname
spring.datasource.driverClassName=org.h2.Driver