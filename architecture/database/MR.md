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
- **user** {id, username, email, password_hash, subscription_plan_id, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **subscription** {id, name, price, features, max_devices, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **profile** {id, user_id, profile_name, avatar_url, is_kids_profile, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Content Management
- **content** {id, title, description, duration, release_date, content_type_id, rating, poster_url, trailer_url, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **serie** {id, title, description, total_seasons, status, poster_url, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **season** {id, season_number, serie_id, title, description, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **episode** {id, title, season_id, episode_number, duration, description, video_url, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Content Categories
- **category** {id, name, description, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Playback Management
- **playback** {id, user_id, content_id, progress, last_watched, completed, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: User Profiles
- **preference** {id, user_id, content_type_preference, language_preference, quality_preference, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Content Library
- **watchlist** {id, user_id, content_id, list_type, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  
- **rating** {id, user_id, content_id, rating_value, comment, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Device Management
- **device** {id, user_id, device_name, device_type, last_used, is_active, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  

## Module: Notifications
- **notification** {id, user_id, message, sent_at, status, type, created_at, created_by, updated_at, updated_by, deleted_at, deleted_by}  


