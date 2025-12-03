INSERT INTO permissions (name, description) VALUES 
('POST_READ', 'Can read posts'),
('POST_WRITE', 'Can create and update posts'),
('POST_DELETE', 'Can delete posts'),
('USER_READ', 'Can read users'),
('USER_WRITE', 'Can create and update users'),
('USER_DELETE', 'Can delete users');

INSERT INTO roles (name) VALUES 
('ADMIN'),
('USER'),
('MODERATOR');

UPDATE users SET username = 'Admin User' WHERE id = 1;
INSERT INTO users (id, username) VALUES (2, 'Regular User') ON CONFLICT DO NOTHING;
INSERT INTO users (id, username) VALUES (3, 'Moderator User') ON CONFLICT DO NOTHING;

INSERT INTO users_roles (user_id, role_id) VALUES 
(1, (SELECT id FROM roles WHERE name = 'ADMIN')),
(2, (SELECT id FROM roles WHERE name = 'USER')),
(3, (SELECT id FROM roles WHERE name = 'MODERATOR'));

INSERT INTO users_permissions (user_id, permission_id) VALUES 
(1, (SELECT id FROM permissions WHERE name = 'POST_READ')),
(1, (SELECT id FROM permissions WHERE name = 'POST_WRITE')),
(1, (SELECT id FROM permissions WHERE name = 'POST_DELETE')),
(2, (SELECT id FROM permissions WHERE name = 'POST_READ')),
(3, (SELECT id FROM permissions WHERE name = 'POST_READ')),
(3, (SELECT id FROM permissions WHERE name = 'POST_WRITE'));

UPDATE users SET email = 'admin@example.com', birth = '1990-01-01', age = 34 WHERE id = 1;
UPDATE users SET email = 'user@example.com', birth = '1995-05-15', age = 29 WHERE id = 2;
UPDATE users SET email = 'moderator@example.com', birth = '1988-08-20', age = 36 WHERE id = 3;
