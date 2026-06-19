INSERT IGNORE INTO departments (id, name, description) VALUES
(1, '開発部', 'システム開発を担当'),
(2, '営業部', '営業・顧客対応を担当'),
(3, '総務部', '総務・人事を担当');

INSERT IGNORE INTO users (id, name, email, password, department_id, position, hire_date) VALUES
(1, '田中 太郎', 'tanaka@example.com', 'hashed_pass', 1, 'エンジニア', '2023-04-01'),
(2, '鈴木 花子', 'suzuki@example.com', 'hashed_pass', 1, 'シニアエンジニア', '2021-07-01'),
(3, '佐藤 一郎', 'sato@example.com', 'hashed_pass', 2, '営業担当', '2022-01-15'),
(4, '山田 美咲', 'yamada@example.com', 'hashed_pass', 3, '総務担当', '2020-04-01');

INSERT IGNORE INTO leave_types (id, name, description, default_days) VALUES
(1, '有給休暇', '年次有給休暇', 20),
(2, '病気休暇', '傷病による休暇', 5),
(3, '特別休暇', '慶弔等の特別休暇', 3);

INSERT IGNORE INTO leave_balances (user_id, leave_type_id, total_days, used_days, year) VALUES
(1, 1, 20, 3, 2026),
(2, 1, 20, 7, 2026),
(3, 1, 20, 1, 2026),
(4, 1, 20, 5, 2026);

INSERT IGNORE INTO attendance_records (user_id, work_date, clock_in, clock_out, status) VALUES
(1, '2026-06-16', '09:00:00', '18:00:00', 'PRESENT'),
(1, '2026-06-17', '09:15:00', '19:30:00', 'LATE'),
(1, '2026-06-18', '08:55:00', '18:00:00', 'PRESENT'),
(2, '2026-06-16', '09:00:00', '18:00:00', 'PRESENT'),
(2, '2026-06-17', '09:00:00', '18:00:00', 'PRESENT'),
(3, '2026-06-16', '09:00:00', '17:30:00', 'PRESENT'),
(3, '2026-06-18', NULL, NULL, 'LEAVE');

INSERT IGNORE INTO leave_requests (user_id, leave_type_id, start_date, end_date, reason, status) VALUES
(1, 1, '2026-06-20', '2026-06-20', '私用のため', 'PENDING'),
(2, 1, '2026-06-25', '2026-06-26', '旅行', 'APPROVED'),
(3, 2, '2026-06-19', '2026-06-19', '体調不良', 'PENDING');

INSERT IGNORE INTO overtime_requests (user_id, work_date, overtime_start, overtime_end, reason, status) VALUES
(1, '2026-06-17', '18:00:00', '20:00:00', 'リリース対応', 'APPROVED'),
(2, '2026-06-16', '18:00:00', '19:30:00', '顧客対応', 'PENDING');