# MongoDB collections and relationships (FSD-33)

## Collections

### users
Stores MANAGER and DEVELOPER accounts.
- `_id`: MongoDB ObjectId (String in Java)
- `name`, `email` (unique index), `password` (BCrypt hash), `role`

### projects
Stores projects and their schedule.
- `_id`
- `name`, `description`, `startDate`, `endDate`

### assignments
Stores assignment requests and their approval state.
- `_id`
- `projectId` -> `projects._id`
- `projectName`
- `developerId` -> `users._id`
- `developerName`, `developerEmail`
- `startDate`, `endDate`, `status`, `remarks`, `updatedAt`

## Relationship summary

| Parent | Child | Relationship | Reason |
|---|---|---|---|
| users | assignments | One developer to many assignments | A developer can work on different projects at different times |
| projects | assignments | One project to many assignments | A project can have multiple developers |

The assignment documents store the parent document IDs as references. They also keep project/developer names and the project date range as a small read-friendly snapshot, so assignment lists can be returned without extra lookups. The source documents remain in their own collections.

## ER-style diagram

```mermaid
erDiagram
    USERS ||--o{ ASSIGNMENTS : receives
    PROJECTS ||--o{ ASSIGNMENTS : contains
    USERS {
        ObjectId _id
        string name
        string email
        string password
        string role
    }
    PROJECTS {
        ObjectId _id
        string name
        string description
        date startDate
        date endDate
    }
    ASSIGNMENTS {
        ObjectId _id
        ObjectId projectId
        ObjectId developerId
        string status
        date startDate
        date endDate
    }
```

## Assignment rules
- A developer can only request an assignment for their own account.
- A manager can assign directly or request approval.
- A developer request remains PENDING until a manager reviews it.
- PENDING and APPROVED assignments are checked for date overlap.
- A manager's approval rechecks overlap against other APPROVED assignments.
- REJECTED assignments do not block future assignments.
