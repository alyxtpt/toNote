-- Users
INSERT INTO users (id, email, password_hash, created_at) VALUES
(1, 'user1@stud.ntnu.no', '$31$16$JYH3YkG91EKqyOT1c9QTUWPz1v43CCMXIZjfzi24gXA', '2026-01-01T10:00:00Z'),
(2, 'user2@stud.ntnu.no', '$31$16$gqJQp5F_SR971Gis1MTcQnXp2S4gNtl72OWPUfsWcTo', '2026-01-01T10:00:00Z');

-- Notes
INSERT INTO notes (id, title, content, created_at, updated_at, author_id) VALUES
(1, 'Note 1', 'Content of note 1', '2026-01-01T11:00:00Z', '2026-01-01T11:00:00Z', 1),
(2, 'Note 2', 'Content of note 2', '2026-01-02T12:00:00Z', '2026-01-02T12:00:00Z', 1),
(3, 'Note 3', 'Content of note 3', '2026-01-03T13:00:00Z', '2026-01-03T13:00:00Z', 2),
(4, 'Note 4', 'Content of note 4', '2026-01-04T14:00:00Z', '2026-01-04T14:00:00Z', 2);

-- Pins
INSERT INTO pins (note_id, user_id) VALUES
(1, 1),
(3, 2);