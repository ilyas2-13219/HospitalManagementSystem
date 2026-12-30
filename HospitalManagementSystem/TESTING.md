# Test Plan and Results

The following scenarios are included for manual verification in the console application. The expected behavior follows the implemented validation and business rules.

| Scenario | Input / action | Expected result |
|---|---|---|
| Create patients and doctors | Run application | Six unique IDs across both subclasses |
| Invalid name / age | Construct with blank name or age outside 0–120; call invalid setter | Constructor uses `Unknown` / `0`; setter preserves previous value |
| Invalid salary | Construct doctor with negative or nonfinite salary | Salary defaults to `0.0`; invalid setter preserves previous value |
| Charge a patient | Patient balance 5000; addCharge(2000) | Returns true; balance becomes 7000 |
| Pay a bill | Balance 7000; payBill(3000) | Returns true; balance becomes 4000 |
| Overpay | Balance 4000; payBill(5000) | Returns false; balance remains 4000 |
| Invalid amount | Try zero, negative, NaN, or infinity | Returns false; balance unchanged |
| Update specialization | Select menu option 8 and update an existing doctor | Appointment referencing that doctor displays the new specialization |
| Display relationships | Select menu options 3 and 4 | Departments show linked doctors; appointments show linked people and owned details |
| Unknown ID | Search for an ID not in the arrays | Error message; menu continues |
| Invalid menu input | Enter text or an unknown number | Error message; menu continues |
| Exit | Select 0 | Application terminates normally |

## Suggested live test
Patient 1 starts with a balance of 5000. Select option `6`, enter patient ID `1`, then amount `2000`. The balance should become `7000`. Select option `7`, enter ID `1`, then amount `3000`; the balance should become `4000`.
