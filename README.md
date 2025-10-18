
# Sevanest - Home & Office Service Platform

This repository contains the full source code for the Sevanest platform, which includes the Android application, the Node.js backend API, and the React admin panel.

## Table of Contents

- [Features](#features)
- [Project Structure](#project-structure)
- [Setup & Installation](#setup--installation)
  - [Prerequisites](#prerequisites)
  - [Backend Setup](#backend-setup)
  - [Android App Setup](#android-app-setup)
  - [Admin Panel Setup](#admin-panel-setup)
- [Deployment](#deployment)
  - [Backend API](#backend-api)
  - [Admin Panel](#admin-panel)
- [API Endpoints](#api-endpoints)

## Features

- **Dual User Roles:** Separate interfaces and logic for Customers and Service Partners.
- **Authentication:** JWT-based authentication with role handling.
- **Marketplace:** Service Partners can list products for sale, which can be purchased by users in the same city.
- **Wallet System:** In-app wallet for both users and partners, with Razorpay integration for recharges.
- **Referral System:** Users can earn wallet credits by referring friends.
- **Subscription Model:** Service Partners must subscribe to receive job notifications.
- **Service Booking:** Users can browse and book services.
- **Admin Panel:** A web-based dashboard to manage users, products, KYC, and more.
- **Firebase Integration:** Push notifications (FCM) and analytics.
- **AdMob Integration:** Banner ads displayed based on wallet balance.

## Project Structure

```
/sevanestapp3
|-- /app           # Android Application (Kotlin, Jetpack Compose)
|-- /backend       # Node.js Backend (Express, MongoDB)
|-- /admin-panel   # React Admin Panel
|-- README.md      # This file
```

## Setup & Installation

### Prerequisites

- Node.js & npm
- Android Studio
- MongoDB (local instance or a MongoDB Atlas cluster)
- A code editor (e.g., VS Code)

### Backend Setup

1.  **Navigate to the backend directory:**
    ```bash
    cd backend
    ```
2.  **Install dependencies:**
    ```bash
    npm install
    ```
3.  **Create a `.env` file** in the `backend` directory and add the following environment variables:
    ```
    MONGO_URI=your_mongodb_connection_string
    JWT_SECRET=a_strong_secret_key_for_jwt
    RAZORPAY_KEY_ID=your_razorpay_key_id
    RAZORPAY_KEY_SECRET=your_razorpay_key_secret
    RAZORPAY_WEBHOOK_SECRET=your_razorpay_webhook_secret
    ```
4.  **Start the server:**
    ```bash
    npm start
    ```
    The API will be running at `http://localhost:5000`.

### Android App Setup

1.  **Open the project** in Android Studio.
2.  **Download `google-services.json`:** Go to your project's settings in the [Firebase Console](https://console.firebase.google.com/), download the `google-services.json` file, and place it in the `app` directory.
3.  **Update Razorpay Key:** Open `app/src/main/java/in/sevanest/sevanestapp/util/payment/PaymentManager.kt` and replace `"YOUR_KEY_ID"` with your actual Razorpay Key ID.
4.  **Update AdMob App ID:** Open `app/src/main/AndroidManifest.xml` and replace the placeholder AdMob App ID with your actual ID.
5.  **Sync Gradle and run the app** on an emulator or a physical device.

### Admin Panel Setup

1.  **Navigate to the admin-panel directory:**
    ```bash
    cd admin-panel
    ```
2.  **Install dependencies:**
    ```bash
    npm install
    ```
3.  **Start the development server:**
    ```bash
    npm start
    ```
    The admin panel will be accessible at `http://localhost:3000`.

## Deployment

### Backend API

The backend can be deployed to a VPS (e.g., on AWS, DigitalOcean, or Linode) running Ubuntu.

1.  **Process Manager (PM2):** Use PM2 to keep the Node.js server running in the background. An example configuration file, `ecosystem.config.js`, is provided.
2.  **Reverse Proxy (Nginx):** Use Nginx to act as a reverse proxy, forwarding requests to the Node.js app and enabling SSL. A sample `nginx.conf` is provided.
3.  **Database:** It is highly recommended to use a managed database service like **MongoDB Atlas** for production.

### Admin Panel

The React admin panel is a static application. It can be built and deployed easily.

1.  **Build the application:**
    ```bash
    npm run build
    ```
2.  **Deploy:** The contents of the `build` directory can be hosted on any static hosting provider (e.g., Netlify, Vercel, AWS S3) or served via Nginx on your VPS.

## API Endpoints

A Postman collection (`postman_collection.json`) is provided in the root directory for easy testing of all backend API endpoints.
