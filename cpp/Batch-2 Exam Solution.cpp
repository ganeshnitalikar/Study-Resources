/*
Golden Star Sports Academy has multiple sports classes.

Your task is to create an object-oriented, menu-driven application to handle the admission process.

Application Requirements:

Create a Person class with data members: name, age

Create a Player class (derived from Person) with data members: id, mobile

Create a Sports class with data members: sports_name, fees

A player can register for multiple sports; maintain a proper relationship between players and sports

A player can enroll in any number of sports (use STL vector)

Menu Options:

Add a new player

Add a new sport

Enroll a player into a sport

Enter player name and display their enrolled sports

Display all players and the sports they are enrolled in

Marks Allocation:

Classes: Person, Player, Sports → 2 + 2 + 2

Add Player + Add Sports → 5 + 5

Enroll player into sport → 5

Display specific player and their sports → 6

Display all players and their sports → 5

Menu-driven program + Naming conventions + Comments → 4 + 2 + 2
*/

#include <iostream>
#include <vector>
#include <string>
using namespace std;

class Person {
protected:
    string name;
    int age;

public:
    Person() {}
    Person(string n, int a) : name(n), age(a) {}

    void setName(string n) { name = n; }
    void setAge(int a) { age = a; }

    string getName() const { return name; }
    int getAge() const { return age; }
};

class Sports;

class Player : public Person {
private:
    int id;
    string mobile;
    vector<Sports*> enrolledSports;  

public:
    Player() {}
    Player(int id, string n, int a, string mob) : Person(n, a), id(id), mobile(mob) {}

    int getId() const { return id; }
    string getMobile() const { return mobile; }

    // enroll player into sport
    void enrollSport(Sports* sport);

    // display all sports of this player
    void displayEnrolledSports() const;
};

// ---------------- Class : Sports ----------------
class Sports {
private:
    string sports_name;
    double fees;

public:
    Sports() {}
    Sports(string sname, double f) : sports_name(sname), fees(f) {}

    string getSportsName() const { return sports_name; }
    double getFees() const { return fees; }
};

void Player::enrollSport(Sports* sport) {
    enrolledSports.push_back(sport);
}

void Player::displayEnrolledSports() const {
    cout << "Player Name : " << name << endl;
    cout << "Age         : " << age << endl;
    cout << "ID          : " << id << endl;
    cout << "Mobile      : " << mobile << endl;
    cout << "Enrolled Sports:" << endl;

    if(enrolledSports.empty()) {
        cout << "   (No sports enrolled)" << endl;
    } else {
        for (auto s : enrolledSports) {
            cout << "   - " << s->getSportsName() << " (Fees: " << s->getFees() << ")" << endl;
        }
    }
    cout << "-----------------------------------" << endl;
}

int main() {
    vector<Player*> players;   // store all players
    vector<Sports*> sports;    // store all sports

    int choice;
    do {
        cout << "\n===== Golden Star Sports Academy =====\n";
        cout << "1. Add a new Player\n";
        cout << "2. Add a new Sport\n";
        cout << "3. Enroll Player into Sport\n";
        cout << "4. Display Specific Player and their Sports\n";
        cout << "5. Display All Players and their Sports\n";
        cout << "6. Exit\n";
        cout << "Enter choice: ";
        cin >> choice;

        switch(choice) {
            case 1: {
                int id, age;
                string name, mobile;
                cout << "Enter Player ID: ";
                cin >> id;
                cin.ignore();
                cout << "Enter Name: ";
                getline(cin, name);
                cout << "Enter Age: ";
                cin >> age;
                cout << "Enter Mobile: ";
                cin >> mobile;

                players.push_back(new Player(id, name, age, mobile));
                cout << " Player added successfully!\n";
                break;
            }

            case 2: {
                string sname;
                double fees;
                cin.ignore();
                cout << "Enter Sport Name: ";
                getline(cin, sname);
                cout << "Enter Fees: ";
                cin >> fees;

                sports.push_back(new Sports(sname, fees));
                cout << " Sport added successfully!\n";
                break;
            }

            case 3: {
                if(players.empty() || sports.empty()) {
                    cout << " Add players and sports first!\n";
                    break;
                }
                string pname;
                cin.ignore();
                cout << "Enter Player Name: ";
                getline(cin, pname);

                // SEARCH player
                Player* foundPlayer = nullptr;
                for(auto p : players) {
                    if(p->getName() == pname) {
                        foundPlayer = p;
                        break;
                    }
                }
                if(!foundPlayer) {
                    cout << " Player not found!\n";
                    break;
                }

                // show available sports
                cout << "Available Sports:\n";
                for(size_t i=0; i<sports.size(); i++) {
                    cout << i+1 << ". " << sports[i]->getSportsName()
                         << " (Fees: " << sports[i]->getFees() << ")\n";
                }

                int sportChoice;
                cout << "Enter sport number to enroll: ";
                cin >> sportChoice;

                if(sportChoice < 1 || sportChoice > (int)sports.size()) {
                    cout << " Invalid sport choice!\n";
                } else {
                    foundPlayer->enrollSport(sports[sportChoice-1]);
                    cout << " Enrolled successfully!\n";
                }
                break;
            }

            case 4: {
                if(players.empty()) {
                    cout << " No players added yet!\n";
                    break;
                }
                string pname;
                cin.ignore();
                cout << "Enter Player Name: ";
                getline(cin, pname);

                bool found = false;
                for(auto p : players) {
                    if(p->getName() == pname) {
                        p->displayEnrolledSports();
                        found = true;
                        break;
                    }
                }
                if(!found) cout << " Player not found!\n";
                break;
            }

            case 5: {
                if(players.empty()) {
                    cout << " No players added yet!\n";
                } else {
                    for(auto p : players) {
                        p->displayEnrolledSports();
                    }
                }
                break;
            }

            case 6:
                cout << "Exiting program...\n";
                break;

            default:
                cout << " Invalid choice! Try again.\n";
        }

    } while(choice != 6);

    // cleanup
// cleanup using index-based loop
for (int i = 0; i < players.size(); i++) {
    delete players[i];
}
for (int i = 0; i < sports.size(); i++) {
    delete sports[i];
}


    return 0;
}
