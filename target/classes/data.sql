INSERT INTO accounts (name, balance) VALUES ('Alice', 1000), ('Bob', 500)
ON CONFLICT (id) DO NOTHING;