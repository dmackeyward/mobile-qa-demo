//
//  LoginUITests.swift
//  PayFlow (sample) — XCUITest example
//
//  Demonstrates: semantic accessibility IDs, explicit waits, one behaviour per test.
//  Adapt the IDs below to match your app's accessibility identifiers.
//

import XCTest

final class LoginUITests: XCTestCase {

    override func setUpWithError() throws {
        continueAfterFailure = false
        XCUIApplication().launch()
    }

    func testLoginWithValidCredentials_navigatesToDashboard() throws {
        let app = XCUIApplication()

        let emailField = app.textFields["email_field"]
        XCTAssertTrue(emailField.waitForExistence(timeout: 5), "Email field not found")
        emailField.tap()
        emailField.typeText("test.user@example.com")

        let passwordField = app.secureTextFields["password_field"]
        passwordField.tap()
        passwordField.typeText("correct-horse-battery-staple")

        app.buttons["login_button"].tap()

        let dashboard = app.otherElements["dashboard_screen"]
        XCTAssertTrue(dashboard.waitForExistence(timeout: 10),
                      "Dashboard did not appear after login")
    }

    func testLoginWithInvalidPassword_showsError() throws {
        let app = XCUIApplication()

        let emailField = app.textFields["email_field"]
        XCTAssertTrue(emailField.waitForExistence(timeout: 5), "Email field not found")
        emailField.tap()
        emailField.typeText("test.user@example.com")

        let passwordField = app.secureTextFields["password_field"]
        passwordField.tap()
        passwordField.typeText("wrong-password")

        app.buttons["login_button"].tap()

        let error = app.staticTexts["Invalid email or password"]
        XCTAssertTrue(error.waitForExistence(timeout: 5),
                      "Expected error message did not appear")
    }
}
