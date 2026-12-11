2. Import the project into Eclipse (File → Import → Existing Projects into Workspace).
3. Create a MySQL database and a `products` table:
   ```sql
   CREATE DATABASE ecommerce;
   USE ecommerce;
   CREATE TABLE products (
     id INT PRIMARY KEY AUTO_INCREMENT,
     name VARCHAR(100),
     category VARCHAR(50),
     price DOUBLE,
     quantity INT
   );
   ```
4. Add the MySQL JDBC connector JAR to the project build path.
5. Update the database URL, username and password in the connection class.
6. Run the main class from Eclipse.

## Author
Komal Baliram Suse
[GitHub](https://github.com/komalsuse) | [LinkedIn](https://linkedin.com/in/komalsuse)
