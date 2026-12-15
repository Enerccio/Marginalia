-- pages (Page): the notes of a user, a small wiki. objectUuid is what the pages belong to (the uuid of a book for the notes of
-- the book, Story Notes), null for the global notes the user reaches from anywhere; it names a namespace, not a row (no join,
-- an extension may use any uuid). The title is unique in a namespace (case insensitive, PageService) and a column because the
-- list, the links and the search work with it; root marks the page a namespace opens on. The text, the tags and the other
-- settings are in the extended content, the text and the title also in _fulltext for the search
CREATE TABLE pages
(
    id              bigint       not null primary key,
    creation        timestamp,
    is_deleted      boolean      not null,
    modification    timestamp,
    uuid            varchar(36)  not null unique,
    extendedContent blob,
    _fulltext       clob,
    userId          bigint,
    title           varchar(255) not null,
    objectUuid      varchar(36),
    root            boolean      not null
);

-- the pages of a namespace of a user, by title
CREATE INDEX ix_pages_namespace ON pages (userId, objectUuid, is_deleted, title);

-- id generator of the entity
CREATE TABLE pages_SEQ
(
    next_val bigint
);
INSERT INTO pages_SEQ (next_val) VALUES (1);
