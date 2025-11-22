package com.tmb.stepdefinitions;

import com.tmb.context.TestContext;
import com.tmb.pages.DragAndDropPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.testng.Assert;

import java.util.List;

public class DragAndDropSteps {

    private final TestContext context;
    private DragAndDropPage dragAndDropPage;

    public DragAndDropSteps(TestContext context) {
        this.context = context;
        this.dragAndDropPage = context.getPageObjectManager().getDragAndDropPage();
    }

    @And("I navigate to drag and drop screen")
    @Step("Navigate to drag and drop screen")
    public void iNavigateToDragAndDropScreen() {
        dragAndDropPage.navigateToDragAndDropScreen();
    }

    @Given("I see draggable elements on screen")
    @Step("Verify draggable elements are visible")
    public void iSeeDraggableElementsOnScreen() {
        Assert.assertTrue(dragAndDropPage.areDraggableElementsVisible(), 
            "Draggable elements should be visible");
    }

    @When("I drag element {string} to drop zone")
    @Step("Drag element {0} to drop zone")
    public void iDragElementToDropZone(String elementName) {
        dragAndDropPage.dragElementToDropZone(elementName);
    }

    @Then("element {string} should be in drop zone")
    @Step("Verify element {0} is in drop zone")
    public void elementShouldBeInDropZone(String elementName) {
        Assert.assertTrue(dragAndDropPage.isElementInDropZone(elementName), 
            "Element should be in drop zone: " + elementName);
    }

    @And("drop zone should show success message")
    @Step("Verify drop zone shows success message")
    public void dropZoneShouldShowSuccessMessage() {
        Assert.assertTrue(dragAndDropPage.isSuccessMessageDisplayed(), 
            "Success message should be displayed");
    }

    @Given("I see multiple draggable elements")
    @Step("Verify multiple draggable elements are visible")
    public void iSeeMultipleDraggableElements() {
        Assert.assertTrue(dragAndDropPage.getNumberOfDraggableElements() > 1, 
            "Multiple draggable elements should be visible");
    }

    @When("I drag the following elements to drop zone:")
    @Step("Drag multiple elements to drop zone")
    public void iDragTheFollowingElementsToDropZone(DataTable dataTable) {
        List<String> elements = dataTable.asList();
        for (String element : elements) {
            dragAndDropPage.dragElementToDropZone(element);
        }
    }

    @Then("all dragged elements should be in drop zone")
    @Step("Verify all dragged elements are in drop zone")
    public void allDraggedElementsShouldBeInDropZone() {
        Assert.assertTrue(dragAndDropPage.areAllElementsInDropZone(), 
            "All dragged elements should be in drop zone");
    }

    @And("elements should maintain correct order")
    @Step("Verify elements maintain correct order")
    public void elementsShouldMaintainCorrectOrder() {
        Assert.assertTrue(dragAndDropPage.isElementOrderCorrect(), 
            "Elements should maintain correct order");
    }

    @Given("I have a list of items")
    @Step("Verify list of items is present")
    public void iHaveAListOfItems() {
        Assert.assertTrue(dragAndDropPage.isItemListDisplayed(), 
            "Item list should be displayed");
    }

    @When("I drag {string} to position {int}")
    @Step("Drag {0} to position {1}")
    public void iDragToPosition(String itemName, int position) {
        dragAndDropPage.dragItemToPosition(itemName, position);
    }

    @Then("items should be reordered correctly")
    @Step("Verify items are reordered correctly")
    public void itemsShouldBeReorderedCorrectly() {
        Assert.assertTrue(dragAndDropPage.isReorderSuccessful(), 
            "Items should be reordered correctly");
    }

    @And("new order should be persisted")
    @Step("Verify new order is persisted")
    public void newOrderShouldBePersisted() {
        Assert.assertTrue(dragAndDropPage.isOrderPersisted(), 
            "New order should be persisted");
    }
}
