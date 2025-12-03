INSERT INTO users (id, username, email, birth, age) VALUES 
(1, 'admin', 'admin@example.com', '1990-01-01', 34),
(2, 'john', 'john@example.com', '1995-05-15', 29);


INSERT INTO posts (id, title, content, user_id) VALUES 
(1, 'Hello World', 'This is an initial seeded post', 1),
(2, 'Second Post', 'This is another post content', 1),
(3, 'John Post', 'This is John first post', 2);
