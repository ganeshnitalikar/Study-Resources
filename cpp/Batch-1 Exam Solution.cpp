/*
A Vehicle Service Station has two types of servicing:

Maintenance / Repairing

Engine / Gear Oil Change

Your task is to design an object-oriented, menu-driven program to generate the bill for vehicle servicing.

For Maintenance / Repairing:

Enter customer name, mobile number, and vehicle number.

Enter the vehicle part to be replaced and its price.

Enter labour charge.

Add 5% GST on purchased part.

Add 5% GST on labour charges.

Calculate and display total bill to be paid.

For Engine / Gear Oil Change:

Enter customer name, mobile number, and vehicle number.

Enter oil brand name and oil price.

Add 12% GST on oil price.

Calculate and display total bill to be paid.
CLASS STRUCTURE =

Servicing Class

Data members: customerName, vehicleNo, mobileNo, totalBill

Getters and setters for all attributes

calculateTotalBill() to be implemented in derived classes

displayBill()

Maintenance Class

Data members: partName, partPrice, labourCharge

Implement calculateTotalBill()

OilChange Class

Data members: oilName, oilPrice

Implement calculateTotalBill()

InvalidPriceException Class

Throw if partPrice, labourCharge, or oilPrice is negative

Message: "Invalid input! Price/Charge cannot be negative."

Marks:

Classes using inheritance, getters/setters → 5 + 5 + 5

Functions → 6

User-defined exception → 6

Menu-driven + multiple files + comments → 5 + 5 + 3*/

#include <iostream>
#include <string>
#include <exception>
using namespace std;

class InvalidPriceException : public exception {
public:
    const char* what() const noexcept override {
        return "Invalid input! Price/Charge cannot be negative.";
    }
};

class Servicing {
protected:
    string customerName;
    string vehicleNo;
    string mobileNo;
    double totalBill;
    string serviceType;

public:
    Servicing() : totalBill(0) {}

    // Setters
    void setCustomerName(const string &name) { customerName = name; }
    void setVehicleNo(const string &vNo) { vehicleNo = vNo; }
    void setMobileNo(const string &mob) { mobileNo = mob; }

    // Getters
    string getCustomerName() const { return customerName; }
    string getVehicleNo() const { return vehicleNo; }
    string getMobileNo() const { return mobileNo; }
    double getTotalBill() const { return totalBill; }

    // Pure virtual
    virtual void calculateTotalBill() = 0;

    // Display Bill
    virtual void displayBill() const {
        cout << "\n----- Vehicle Service Bill -----\n";
        cout << "Service Type  : " << serviceType << endl;
        cout << "Customer Name : " << customerName << endl;
        cout << "Mobile Number : " << mobileNo << endl;
        cout << "Vehicle Number: " << vehicleNo << endl;
        cout << "Total Bill    : " << totalBill << " Rs" << endl;
        cout << "--------------------------------\n";
    }

    virtual ~Servicing() {}
};

class Maintenance : public Servicing {
private:
    string partName;
    double partPrice;
    double labourCharge;

public:
    void acceptDetails() {
        serviceType = "Maintenance / Repairing";
        cin.ignore();
        cout << "Enter Customer Name: ";
        getline(cin, customerName);
        cout << "Enter Mobile Number: ";
        getline(cin, mobileNo);
        cout << "Enter Vehicle Number: ";
        getline(cin, vehicleNo);
        cout << "Enter Part Name: ";
        getline(cin, partName);
        cout << "Enter Part Price: ";
        cin >> partPrice;
        if (partPrice < 0) throw InvalidPriceException();
        cout << "Enter Labour Charge: ";
        cin >> labourCharge;
        if (labourCharge < 0) throw InvalidPriceException();
    }

    void calculateTotalBill() override {
        double gstPart = 0.05 * partPrice;
        double gstLabour = 0.05 * labourCharge;
        totalBill = partPrice + gstPart + labourCharge + gstLabour;
    }

    void displayBill() const override {
        Servicing::displayBill();
        cout << "Part Replaced : " << partName << endl;
        cout << "--------------------------------\n";
    }
};

class OilChange : public Servicing {
private:
    string oilName;
    double oilPrice;

public:
    void acceptDetails() {
        serviceType = "Engine / Gear Oil Change";
        cin.ignore();
        cout << "Enter Customer Name: ";
        getline(cin, customerName);
        cout << "Enter Mobile Number: ";
        getline(cin, mobileNo);
        cout << "Enter Vehicle Number: ";
        getline(cin, vehicleNo);
        cout << "Enter Oil Brand Name: ";
        getline(cin, oilName);
        cout << "Enter Oil Price: ";
        cin >> oilPrice;
        if (oilPrice < 0) throw InvalidPriceException();
    }

    void calculateTotalBill() override {
        double gst = 0.12 * oilPrice;
        totalBill = oilPrice + gst;
    }

    void displayBill() const override {
        Servicing::displayBill();
        cout << "Oil Brand     : " << oilName << endl;
        cout << "--------------------------------\n";
    }
};

int main() {
    int choice;
    Servicing* service = nullptr;

    do {
        cout << "\n===== Vehicle Service Station =====\n";
        cout << "1. Maintenance / Repairing\n";
        cout << "2. Engine / Gear Oil Change\n";
        cout << "3. Exit\n";
        cout << "Enter choice: ";
        cin >> choice;

        try {
            switch(choice) {
                case 1:
                    service = new Maintenance(); //Upcasting
                    ((Maintenance*)service)->acceptDetails(); //  Downcasting: To call acceptDetails()
                    service->calculateTotalBill();
                    service->displayBill();
                    delete service;
                    break;

                case 2:
                    service = new OilChange(); //  Upcasting
                    ((OilChange*)service)->acceptDetails();//  Downcasting: To call acceptDetails()
                    service->calculateTotalBill();
                    service->displayBill();
                    delete service;
                    break;

                case 3:
                    cout << "Exiting program...\n";
                    break;

                default:
                    cout << "Invalid choice! Try again.\n";
            }
        } catch (InvalidPriceException &e) {
            cout << "Error: " << e.what() << endl;
        }

    } while(choice != 3);

    return 0;
}
