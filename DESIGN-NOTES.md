Dependency inversion and layered separation are applied in ProductService.java by injecting the ProductRepository 
interface rather than storing products directly in the service class. In unit tests, ProductService can now be 
instantiated directly with new ProductService(...) and a test or fake ProductRepository implementation without 
starting the Spring container or relying on field injection. Moving to a database would mean adding a new 
ProductRepository implementation (such as a JDBC or JPA repository) while ProductService.java and ProductController.java
remain unchanged.