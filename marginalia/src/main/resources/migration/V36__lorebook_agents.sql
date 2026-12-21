-- lorebook agents: an agent works on one book (manuscript_id) or on one lorebook with its subbooks (lorebook_id), never both;
-- nullable like manuscript_id, the cleanup nulls the reference before it purges the owner
ALTER TABLE agents ADD COLUMN lorebook_id bigint;

CREATE INDEX ix_agents_lorebook ON agents (lorebook_id, is_deleted);
