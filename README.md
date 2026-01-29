# AndriodApplication
# Email + OTP Authentication App

## 1. OTP Logic and Expiry Handling
The OTP is generated locally as a random 6-digit number when the user taps “Send OTP”.
Each OTP:
- Is valid for **60 seconds**
- Allows a maximum of **3 validation attempts**

The OTP expiry is handled using timestamps.  
If the current time exceeds 60 seconds from OTP generation, the OTP is marked invalid.
If the attempt count exceeds 3, validation is blocked.
Generating a new OTP automatically invalidates the previous one.


## 2. Data Structures Used
OTP data is stored using a **Map<String, OtpData>**, where:
- Key → Email address
- Value → OTP value, creation time, and attempt count

This structure was chosen because:
- OTPs must be stored **per email**
- Lookup by email is fast and simple
- It allows easy replacement when a new OTP is generated


## 3. External SDK Used
**Timber** was used as the external SDK.

Reason:
- Lightweight and easy to integrate
- Provides structured logging for debugging
- Suitable for local-only apps without backend dependency

Logged events:
- OTP generated
- OTP validation success
- OTP validation failure
- Logout event


## 4. AI (GPT) Usage Disclosure
GPT was used for:
- Clarifying Jetpack Compose concepts
- Understanding MVVM and state management patterns
- Discussing OTP edge cases and flow design

All application logic, UI structure, and state handling were implemented manually with full understanding.
