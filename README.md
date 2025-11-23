Para aplicação funcionar, necessário criar banco de dados como descrito no arquivo properties:

spring.application.name=ProjetoAplicadoIII
spring.datasource.url=jdbc:mariadb://localhost:3306/clinica
spring.datasource.username=root
spring.datasource.password=12345
spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.show_sql=true

spring.thymeleaf.prefix=classpath:/templates/
spring.resources.static-locations=classpath:/static/

spring.thymeleaf.suffix=.html
