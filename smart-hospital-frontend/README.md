# Smart Outpatient Hospital Management System Frontend

## Overview

This frontend is the hospital edition of the project and now provides hospital management pages for:

- hospital login
- department management
- doctor management
- patient management
- schedule management
- appointment management
- billing management
- medical record management
- report dashboard

## Tech stack

- Vue 3
- Vite
- TypeScript
- Pinia
- Vue Router
- Element Plus
- ECharts

## Development

```bash
npm install
npm run dev
```

Current frontend proxy forwards:

- `/hospital`

to the backend service.

## Current main routes

- `/login`
- `/hospital-home`
- `/department`
- `/doctor`
- `/patient`
- `/schedule`
- `/appointment`
- `/billing`
- `/record`
- `/report`

## API prefix

Frontend calls backend through:

- `/hospital/api`

## Notes

- cookie login is enabled
- old business pages and generated API files have been isolated to:
  - `smart-hospital-frontend/_legacy_project_backup`

## Related docs

- [HOSPITAL_FRONTEND_API_DOC.md](/Users/wyy/Desktop/code/Javaproject/firstproj/HOSPITAL_FRONTEND_API_DOC.md)
- [HOSPITAL_FRONTEND_ROUTE_DOC.md](/Users/wyy/Desktop/code/Javaproject/firstproj/HOSPITAL_FRONTEND_ROUTE_DOC.md)
- [HOSPITAL_WEB_OBJECTS_GUIDE.md](/Users/wyy/Desktop/code/Javaproject/firstproj/HOSPITAL_WEB_OBJECTS_GUIDE.md)
