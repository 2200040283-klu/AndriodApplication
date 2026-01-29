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


## 4. AI (Gemini) Usage Disclosure
Gemini was used for:
- Understanding Jetpack Compose concepts
- Clarifying MVVM architecture and state management
- Discussing OTP flow, expiry handling, and edge cases

All core logic, UI implementation, data structures, and session handling were written manually with full understanding.  
AI assistance was used only as a learning and reference tool, not for direct copy-paste solutions.

