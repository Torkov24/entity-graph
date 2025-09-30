-- Insert Authors
INSERT INTO authors (name, email) VALUES
('J.K. Rowling', 'jkrowling@literature.com'),
('Stephen King', 'stephenking@literature.com'),
('George R.R. Martin', 'georgertmartin@literature.com'),
('Agatha Christie', 'agathachristie@literature.com'),
('J.R.R. Tolkien', 'jrrtolkien@literature.com'),
('Isaac Asimov', 'isaacasimov@literature.com'),
('Arthur Conan Doyle', 'arthurconandoyle@literature.com'),
('Jane Austen', 'janeausten@literature.com'),
('Mark Twain', 'marktwain@literature.com'),
('Charles Dickens', 'charlesdickens@literature.com'),
('Ernest Hemingway', 'ernesthemingway@literature.com'),
('F. Scott Fitzgerald', 'fscottfitzgerald@literature.com'),
('Harper Lee', 'harperlee@literature.com'),
('George Orwell', 'georgeorwell@literature.com'),
('Ray Bradbury', 'raybradbury@literature.com'),
('Kurt Vonnegut', 'kurtvonnegut@literature.com'),
('Margaret Atwood', 'margaretatwood@literature.com'),
('Toni Morrison', 'tonimorrison@literature.com'),
('Gabriel García Márquez', 'gabrielgarciamarquez@literature.com'),
('Paulo Coelho', 'paulocoelho@literature.com');

-- Insert Books
INSERT INTO books (title, isbn) VALUES
('The Enchanted Forest', 'ISBN-978-0-100000-X'),
('Mystery of the Lost Key', 'ISBN-978-0-100001-X'),
('Dragons and Legends', 'ISBN-978-0-100002-X'),
('The Secret Garden Chronicles', 'ISBN-978-0-100003-X'),
('Adventures in Wonderland', 'ISBN-978-0-100004-X'),
('The Time Traveler''s Quest', 'ISBN-978-0-100005-X'),
('Mysteries of the Ancient World', 'ISBN-978-0-100006-X'),
('The Forgotten Kingdom', 'ISBN-978-0-100007-X'),
('Tales of Magic and Wonder', 'ISBN-978-0-100008-X'),
('The Last Guardian''s Journey', 'ISBN-978-0-100009-X');

-- Insert Book-Author relationships
-- Book 1: The Enchanted Forest (1 author)
INSERT INTO book_authors (book_id, author_id) VALUES (1, 1);

-- Book 2: Mystery of the Lost Key (2 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (2, 2), (2, 3);

-- Book 3: Dragons and Legends (3 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (3, 4), (3, 5), (3, 6);

-- Book 4: The Secret Garden Chronicles (4 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (4, 7), (4, 8), (4, 9), (4, 10);

-- Book 5: Adventures in Wonderland (1 author)
INSERT INTO book_authors (book_id, author_id) VALUES (5, 11);

-- Book 6: The Time Traveler's Quest (2 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (6, 12), (6, 13);

-- Book 7: Mysteries of the Ancient World (3 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (7, 14), (7, 15), (7, 16);

-- Book 8: The Forgotten Kingdom (4 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (8, 17), (8, 18), (8, 19), (8, 20);

-- Book 9: Tales of Magic and Wonder (1 author)
INSERT INTO book_authors (book_id, author_id) VALUES (9, 1);

-- Book 10: The Last Guardian's Journey (2 authors)
INSERT INTO book_authors (book_id, author_id) VALUES (10, 2), (10, 4);
