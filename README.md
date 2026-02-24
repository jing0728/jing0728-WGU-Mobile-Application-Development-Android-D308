# Vacation Scheduler - Android Mobile Application

## Application Purpose

The Vacation Scheduler is a comprehensive Android mobile application designed to help travelers efficiently plan, organize, and manage their vacation trips and associated excursions. The application provides a user-friendly interface for tracking vacation details, scheduling activities, setting reminders, and sharing trip information.

### Key Features
- Create, edit, and manage multiple vacation plans
- Add and organize excursions for each vacation
- Set date-based notifications and reminders
- Share vacation details via email, SMS, or other platforms
- Comprehensive data validation and user input verification
- Offline data storage using Room database

## Application Operation Instructions

### Getting Started
1. **Launch the Application**: Tap the Vacation Scheduler icon on your device
2. **Main Screen**: View the welcome interface with application description
3. **Access Vacations**: Tap "View My Vacations" to begin managing your trips

### Managing Vacations

#### Adding a New Vacation
1. From the vacation list screen, tap the **floating action button (+)**
2. Fill in the required vacation details:
   - **Vacation Title**: Enter a descriptive name (e.g., "Summer Beach Trip")
   - **Hotel/Accommodation**: Specify where you'll be staying
   - **Start Date**: Use MM/dd/yyyy format
   - **End Date**: Use MM/dd/yyyy format (must be after start date)
3. Tap **"Save"** to create the vacation

#### Editing an Existing Vacation
1. From the vacation list, **tap any vacation card**
2. Modify the desired information in the detail view
3. Tap **"Save"** to update changes

#### Deleting a Vacation
1. Open the vacation detail view
2. Tap **"Delete"** button
3. Confirm deletion (Note: Vacations with associated excursions cannot be deleted)

### Managing Excursions

#### Adding Excursions to a Vacation
1. Open any vacation detail view
2. Tap the **small floating action button (+)** in the excursions section
3. Enter excursion details:
   - **Excursion Title**: Activity name (e.g., "Snorkeling Tour")
   - **Date**: Must be within the vacation date range (MM/dd/yyyy format)
4. Tap **"Save"** to add the excursion

#### Editing Excursions
1. From vacation detail view, **tap any excursion item**
2. Modify the excursion information
3. Tap **"Save"** to update

### Notification Features

#### Setting Vacation Alerts
1. In vacation detail view, use the alert buttons:
   - **"Start Alert"**: Sets notification for vacation start date
   - **"End Alert"**: Sets notification for vacation end date
2. Alerts trigger at 8:00 AM on the specified dates

#### Setting Excursion Alerts
1. In excursion detail view, tap **"Set Alert"**
2. Notification will trigger at 8:00 AM on the excursion date

### Sharing Functionality
1. In vacation detail view, tap **"Share"**
2. Choose your preferred sharing method (Email, SMS, etc.)
3. Vacation details will be automatically populated in the message

### Data Validation Features
- **Date Format Validation**: All dates must be in MM/dd/yyyy format
- **Date Logic Validation**: End dates must be after start dates
- **Range Validation**: Excursion dates must fall within vacation dates
- **Required Field Validation**: All mandatory fields must be completed

### Navigation
- Use device **back button** or **arrow buttons** to navigate between screens
- Main navigation flow: Home → Vacation List → Vacation Detail → Excursion Detail

## Technical Specifications

### Android Version Compatibility
- **Minimum SDK**: API 26 (Android 8.0 Oreo)
- **Target SDK**: API 34 (Android 14)
- **Signed APK Deployment**: Compatible with Android 8.0 and higher

### Architecture
- **Database**: Room Framework with SQLite
- **Programming Language**: Java
- **UI Framework**: Android Views with Material Design
- **Build System**: Gradle

## Rubric Aspects Coverage

### Functional Requirements (Part B)
- **B1**: ✅ Vacation CRUD operations with validation
- **B2**: ✅ Complete vacation entity with all required fields
- **B3a-h**: ✅ All vacation features including alerts, sharing, and excursion management
- **B4**: ✅ Excursion entity with title and date fields
- **B5a-e**: ✅ Complete excursion functionality with validation

### GUI Requirements (Part C)
- **Home Screen**: ✅ MainActivity with welcome interface
- **Vacation List**: ✅ RecyclerView with vacation cards
- **Vacation Detail**: ✅ Comprehensive detail and edit interface
- **Excursion List**: ✅ Embedded in vacation detail view
- **Excursion Detail**: ✅ Dedicated excursion management interface

### Database Requirements
- **Room Framework**: ✅ Complete implementation with entities, DAOs, and database
- **Data Relationships**: ✅ Foreign key constraints between vacations and excursions
- **Validation**: ✅ Comprehensive input validation and business logic


## Installation Instructions
1. Download the signed APK file
2. Enable "Install from Unknown Sources" in device settings
3. Install the APK file
4. Grant necessary permissions for notifications

## Support and Troubleshooting
- Ensure device runs Android 8.0 or higher
- Grant notification permissions for alert functionality
- Use MM/dd/yyyy date format for all date inputs
- Remove associated excursions before deleting vacations

## GitLab Link 
https://gitlab.com/wgu-gitlab-environment/student-repos/jwang104/d308-mobile-application-development-android/-/tree/working?ref_type=heads

---
*Developed for WGU ACN3 - Mobile Application Development*