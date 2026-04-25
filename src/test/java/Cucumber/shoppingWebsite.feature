@tag
  Feature: Purchase order from E-commerce website


    Background:
      Given I landed on e-commerce website

    @Regression
    Scenario Outline: positive test od purchasing order
      Given Logged in with username<username> and <password>
      When add product <ProductName> to cart
      And checkout <ProductName> and submit the order
      Then "THANK YOU FOR THE ORDER." message is displayed on conformationpage


      Examples:
        | username         | password  | ProductName |
        | Yash12@gmail.com | Yash@1998 | ZARA COAT 3 |

