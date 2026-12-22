Feature: Verify Para Bank Login and Registration flows

Scenario: Verify registration of a new customer
Given I open the ParaBank application.
And  I click the Register link.
When I Enter the customer's first name "Smith"
#And  I Enter the customer's last name "Williums"
#And  I Enter a valid street address "Eastern Road"
#And  I enter the City "New York" and State "NY"
#And  I Enter the ZIP code "10009"
#And  I Enter a valid phone number "1234568524"
#And  I Enter the SSN in the expected format "456852159"
#And  I Enter a unique username "Test123"
#And  I Enter a valid password "123456"
#And  I Enter the same password in the confirmation field "123456"
#And  I Click the Register button.
#Then I Verify the registration confirmation or resulting page.
#And I click on Update Contact Info link
#And I Verify the existing details
#And I click on Logout button
#  And i Verify product name "Mobile"
#  And I procced on Product details page with Add to card "true"
#
##==========================================================================
#Scenario: Verify update profile Info of a new customer
#Given I open the ParaBank application.
#And  I click the Register link.
#When I enter the customer details with :
#    | Filed         | Value        |
#    | Fist Name     | Smith        |
#    | Last Name     | Williums     |
#    | Street Address | Eastern Road |
#    | City          | New York     |
#    | State         | NY           |
#    | Zip Code      | 10009        |
#    | SSN           | 159852456    |
#    | Phone Number  | 1234568521   |
#    |  UserNme      | Test123      |
#    | Password      | 123456       |
#And  I Click the Register button.
#Then I Verify the registration confirmation or resulting page.
#And I click on Update Contact Info link
#And I Verify the existing details
#
##==========================================================================
##// One time execution with fixed data
#Scenario: Verify registration of a new customer
#Given I open the ParaBank application.
#And  I click the Login link.
#And I verify the page Header as "Para Bank Login"
#When I enter the Username "User123"
#And I enter the password "1234568521"
#And I enter the Login Button
#
##===========================================================================
##// Multiple time execution with diffrent data given in Example
#@TC12345
#Scenario Outline : Verify registration of a new customer
#Given I open the ParaBank application.
#And  I click the Login link.
#And I verify the page Header as "Para Bank Login"
#When I enter the Username "<UserName>"
#And I enter the password <Password>
#And I enter the Login Button
#And Verify login is successfull nor not
#
#@valid
#Examples: Valid User names
#
#    | UserName | Password     |
#    | User123  | 1234568521   |
#    | User789  | Test123      |
#    | User852  | 123456       |
#
#@invalid
#Examples: Invalid User names
#
#    | UserName | Password     |
#    | User444  | 1234568521   |
#    | User666  | Test123      |
#    | User258  | 123456       |

#=======================================================================

#Scenario Outline: Verify update profile Info of a new customer
#Given I open the ParaBank application.
#And  I click the Register link.
#When I Enter the customer's first name "<FirstName>"
#And  I Enter the customer's last name "<LastName>"
#And  I Enter a valid street address "Eastern Road"
#And  I enter the City "New York" and State "NY"
#And  I Enter the ZIP code "10009"
#And  I Enter a valid phone number "1234568524"
#And  I Enter the SSN in the expected format "456852159"
#And  I Enter a unique username "<UserName>"
#And  I Enter a valid password "<Password>"
#And  I Enter the same password in the confirmation field <Password>
#And  I Click the Register button.
#Then I Verify the registration confirmation or resulting page.
#And I click on Update Contact Info link
#And I Verify the existing details
#And I click on Logout button
#
#Examples: Valid User names
#
#     | FirstName   | LastName     | UserName | Password     |
#     | Jim         | Willium      | User444  | 1234568521   |
#     | Kim         | Libock       | User666  | Test123      |
#     | Smith       | Walter       | User258  | 123456       |
#     | null        | Walter       | User258  | 123456       |


#=================================================================================================
#Amezon :
#
#TC  - Search Product
#TC - Add to Card
#TC - Quntity + 1 then - 1
#TC - But Product
#
#Combine into 1 Scenarios
#
#Given Loin
#search mobile
#When verify seach relasult
#Se;lect the 1st rsult
#veroify product details
#click on add to cart
#Go to cart page and verify product details
#click on quantuty + 1
#Then verify price and quntuty click on buy product
#add adress
#add payent details
#click on checkout
# verify the priduct details on checkout page
#


























