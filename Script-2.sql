-- 演習用の初期データ。新規に用意したDBに一度実行します。
-- テスト用パスワードは全員 Training123!。保存する値はPBKDF2のハッシュです。
SET NAMES utf8mb4;
USE task_share_sp1;
START TRANSACTION;

INSERT INTO teams (id, name) VALUES (1, '開発チームA'), (2, '開発チームB');
INSERT INTO users (id, display_name, email, password_hash, team_id) VALUES
    (1, '田中', 'tanaka@example.test', '01010101010101010101010101010101:d780fa5d4bf3a453f253e05b8ebac5be349ef4c545e535a31af34a594ac69f3a', 1),
    (2, '佐藤', 'sato@example.test', '02020202020202020202020202020202:570a7c162d6350617f51628440bda1a4947cfda5eac15a7848d2005d9c43432d', 1),
    (3, '伊藤', 'ito@example.test', '03030303030303030303030303030303:333bfea49438cab7cda6affb93b96493cfe40a5711e0b909dde1cfa1d5634d15', 2);

INSERT INTO tasks (id, content, due_date, status, assignee_id) VALUES
    (1, '受入テスト準備', CURRENT_DATE + INTERVAL 1 DAY, 'TODO', 1),
    (2, '一覧画面の実装', CURRENT_DATE + INTERVAL 1 DAY, 'DOING', 2),
    (3, 'DBの初期構築', CURRENT_DATE - INTERVAL 1 DAY, 'DONE', 1),
    (4, 'チームBの設計レビュー', CURRENT_DATE + INTERVAL 2 DAY, 'TODO', 3);

COMMIT;
