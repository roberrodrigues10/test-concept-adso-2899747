# Streaming System – Refined Data Model

## 🧭 Conventions
- Tables and columns use **snake_case**, in **singular**.  
- Primary keys are **UUID** generated with `gen_random_uuid()` (`CREATE EXTENSION pgcrypto;`).  
- **Audit fields (7):**  
  - `status`  
  - `created_at` / `created_by`  
  - `updated_at` / `updated_by`  
  - `deleted_at` / `deleted_by`  
- Foreign Keys use **ON UPDATE CASCADE** and **ON DELETE** rules appropriate to the domain.  
- **Unique constraints** on codes and names (scoped where applicable).  

---

## Module: User Management
- **user** {id, username, email, password_hash, first_name, last_name, phone, birth_date, gender, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **subscription** {id, user_id, plan_name, start_date, end_date, status, price, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **profile** {id, user_id, display_name, bio, avatar_url, preferences, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Content Management
- **content** {id, title, description, duration, release_date, content_type, file_url, thumbnail_url, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **serie** {id, title, description, total_seasons, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **season** {id, serie_id, season_number, title, description, release_date, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **episode** {id, season_id, episode_number, title, description, duration, file_url, thumbnail_url, release_date, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Content Categories
- **category** {id, name, description, color, icon, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **content_category** {id, content_id, category_id, created_at, created_by}  

## Module: Playback Management
- **playback** {id, user_id, content_id, start_time, end_time, duration_watched, progress_percentage, device_info, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: User Profiles
- **preference** {id, user_id, preference_key, preference_value, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Content Library
- **watchlist** {id, user_id, content_id, added_at, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **rating** {id, user_id, content_id, rating_value, review_text, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Device Management
- **device** {id, user_id, device_name, device_type, device_os, last_used, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Notifications
- **notification** {id, user_id, title, message, notification_type, is_read, sent_at, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Subscription Plans
- **subscription_plan** {id, plan_name, description, price, duration_days, features, max_devices, max_quality, status, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
