CREATE TABLE IF NOT EXISTS users (
  id varchar PRIMARY KEY,
  email text NOT NULL,
  display_name text NOT NULL,
  safety_score integer NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS scan_history (
  id varchar PRIMARY KEY,
  target text NOT NULL,
  type text NOT NULL,
  risk_score integer NOT NULL,
  risk_level text NOT NULL,
  red_flags text NOT NULL DEFAULT '',
  recommendations text NOT NULL DEFAULT '',
  created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS security_alerts (
  id varchar PRIMARY KEY,
  title text NOT NULL,
  summary text NOT NULL,
  tag text NOT NULL,
  time_ago text NOT NULL,
  is_urgent boolean NOT NULL DEFAULT false,
  created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS incident_reports (
  id varchar PRIMARY KEY,
  target text NOT NULL,
  details text NOT NULL,
  status text NOT NULL
);

CREATE TABLE IF NOT EXISTS volunteer_registrations (
  id varchar PRIMARY KEY,
  full_name text NOT NULL,
  school text NOT NULL,
  phone text
);

ALTER TABLE users ADD COLUMN IF NOT EXISTS password_hash text;
CREATE UNIQUE INDEX IF NOT EXISTS trustnet_users_email ON users (email);
ALTER TABLE scan_history ADD COLUMN IF NOT EXISTS user_id varchar REFERENCES users(id);
CREATE INDEX IF NOT EXISTS trustnet_scan_owner ON scan_history (user_id, created_at DESC);
CREATE TABLE IF NOT EXISTS trustnet_sessions (
  token_hash text PRIMARY KEY,
  user_id varchar NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  expires_at timestamptz NOT NULL
);
