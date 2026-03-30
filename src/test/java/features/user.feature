Feature: User CRUD Operations

    Scenario: Get all users
        Given I send GET request to get users
        Then I should get status code 200

    Scenario: Create user
        Given I send POST request to create user
        Then I should get status code 201

    Scenario: Update user
        Given I send PUT request to update user
        Then I should get status code 200

    Scenario: Delete user
        Given I send DELETE request to delete user
        Then I should get status code 200