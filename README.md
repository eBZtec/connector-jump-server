# Jump Server connector for Evolveum midPoint using ConnID Framework

This is a connector for provisioning and managing Users, Groups and Orgs for Jump Server.

## Capabilities and Features

| Features          |         |                                                                   |
|-------------------|---------|-------------------------------------------------------------------|
| Schema            | YES     | Users, User Groups and Orgs                                       |
| Live Sync         | NO      |                                                                   |
| Password          | YES     |                                                                   |
| Activation        | YES     |                                                                   |
| Filtering         | PARTIAL | Can filter by UID, username, and name  (only "EqualsFilter")      |
| Native Attributes | YES     | Uses ri:username instead icfs:name, and ri:id instead of icfs:uid |
| Provisioning      | YES     | User and User Groups                                              |
| Create            | YES     | User and User Groups                                              |
| Update            | YES     | User and User Groups                                              |
| Delete            | YES     | User, User Groups and Orgs                                        |
| Search            | YES     | User, User Groups and Orgs                                        |

## Limitations

This connector does not provide full support for "System Roles", this feature is in the roadmap for version v1.1.0.

## Attributes Schema

### User Schema

| Attribute                  | Type          | Required | Description                                    |
|----------------------------|---------------|----------|------------------------------------------------|
| id                         | String        | Yes      |                                                |
| name                       | String        | Yes      |                                                |
| email                      | String        | Yes      |                                                |
| username                   | String        | Yes      |                                                |
| mfa_level                  | String        | No       |                                                |
| source                     | String (JSON) | No       |                                                |
| groups                     | List (JSON)   | No       |                                                |
| system_roles               | List (JSON)   | No       |                                                |
| wechat                     | String        | No       |                                                |
| phone                      | JSON          | No       | format {"code": "+XX", "phone": "XXXXX-XXXXX"} |
| ukey_sn                    | String        | No       |                                                |
| avatar_url                 | String        | No       |                                                |
| labels                     | List (JSON)   | No       |                                                |
| is_superuser               | Boolean       | No       |                                                |
| is_service_account         | Boolean       | No       |                                                |
| is_valid                   | Boolean       | No       |                                                |
| is_expired                 | Boolean       | No       |                                                |
| is_active                  | Boolean       | No       |                                                |
| is_otp_secret_key_bound    | Boolean       | No       |                                                |
| can_public_key_auth        | Boolean       | No       |                                                |
| can_ukey_auth              | Boolean       | No       |                                                |
| mfa_enabled                | Boolean       | No       |                                                |
| need_update_password       | Boolean       | No       |                                                |
| is_face_code_set           | Boolean       | No       |                                                |
| mfa_force_enabled          | Boolean       | No       |                                                |
| login_blocked              | Boolean       | No       |                                                |
| date_expired               | String        | No       |                                                |
| date_joined                | String        | No       |                                                |
| last_login                 | String        | No       |                                                |
| date_updated               | String        | No       |                                                |
| date_api_key_last_used     | String        | No       |                                                |
| date_password_last_updated | String        | No       |                                                |
| created_by                 | String        | No       |                                                |
| updated_by                 | String        | No       |                                                |
| comment                    | String        | No       |                                                |

### User Group Schema

| Attribute    | Type        | Required | Description                                    |
|--------------|-------------|----------|------------------------------------------------|
| id           | String      | Yes      |                                                |
| name         | String      | Yes      |                                                |
| labels       | List (JSON) | No       |                                                |
| org_id       | String      | No       |                                                |
| org_name     | String      | No       |                                                |
| date_created | String      | No       |                                                |
| created_by   | String      | No       |                                                |
| comment      | String      | No       |                                                |
| users_amount | Integer     | No       |                                                |

## Org Schema

| Attribute                              | Type        | Required | Description                                    |
|----------------------------------------|-------------|----------|------------------------------------------------|
| id                                     | String      | Yes      |                                                |
| name                                   | String      | Yes      |                                                |
| resource_statistics.users_amount       | Integer     | No       |                                                |
| resource_statistics.groups_amount      | Integer     | No       |                                                |
| resource_statistics.assets_amount      | Integer     | No       |                                                |
| resource_statistics.nodes_amount       | Integer     | No       |                                                |
| resource_statistics.zones_amount       | Integer     | No       |                                                |
| resource_statistics.gateways_amount    | Integer     | No       |                                                |
| resource_statistics.asset_perms_amount | Integer     | No       |                                                |
| is_default                             | Boolean     | No       |                                                |
| is_root                                | Boolean     | No       |                                                |
| internal                               | Boolean     | No       |                                                |
| date_created                           | String      | No       |                                                |
| created_by                             | String      | No       |                                                |
| comment                                | String      | No       |                                                |

## Future

Implement "System Role" managing and provisioning in version 1.1.0.

## Future

Implement [Association By Reference](https://docs.evolveum.com/midpoint/devel/design/associations-4.9/) for Groups and Collections and vice versa.

## Build

### Maven

* Download Connector for Jump Server source code from GitHub.
* build connector with maven:
```
mvn clean install
```
* find connector-jump-server-{version}.jar in ```/target``` folder

### Installation 

* Copy/move connector-jump-server-{version}.jar to ```{midPoint_home}/connid-connectors/``` directory
* Upload the objects on "examples" folder, inside the connector project, as a start point

### Integration Tests
