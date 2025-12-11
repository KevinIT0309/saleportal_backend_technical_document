CREATE TABLE group_promotions (
  group_id BIGINT NOT NULL,
   promotion_id BIGINT NOT NULL,
   CONSTRAINT pk_group_promotions PRIMARY KEY (group_id, promotion_id)
);

ALTER TABLE f4_help_possible_entries ADD CONSTRAINT uc_5bbf899e0ef121ee84d1ce573 UNIQUE (entry_value, f4_help_field_id);

ALTER TABLE group_promotions ADD CONSTRAINT fk_gropro_on_group FOREIGN KEY (group_id) REFERENCES groups (id);

ALTER TABLE group_promotions ADD CONSTRAINT fk_gropro_on_promotion FOREIGN KEY (promotion_id) REFERENCES promotions (id);

ALTER TABLE user_promotions DROP CONSTRAINT fkmn41clkojlmywpsgbgmltkcwu;

ALTER TABLE user_promotions DROP CONSTRAINT fkt48sqypmf97fs19jgx5t9lglr;

DROP TABLE user_promotions CASCADE;