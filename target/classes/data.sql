INSERT IGNORE INTO users (id, username, email) VALUES (1, 'alice', 'alice@example.com');
INSERT IGNORE INTO users (id, username, email) VALUES (2, 'bob', 'bob@example.com');
INSERT IGNORE INTO users (id, username, email) VALUES (3, 'charlie', 'charlie@example.com');

INSERT IGNORE INTO user_points (user_id, points) VALUES (1, 100);
INSERT IGNORE INTO user_points (user_id, points) VALUES (2, 50);
INSERT IGNORE INTO user_points (user_id, points) VALUES (3, 0);


