CREATE TABLE IF NOT EXISTS book (
                                    id INT AUTO_INCREMENT PRIMARY KEY,
                                    book_name VARCHAR(100),
    author VARCHAR(50),
    price DOUBLE,
    stock INT
    );