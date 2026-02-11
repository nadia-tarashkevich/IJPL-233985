package com.github.nadiatarashkevich.ijpl233985;

import com.intellij.testFramework.fixtures.BasePlatformTestCase;
import org.junit.Assert;

public class TestDialogTest extends BasePlatformTestCase {

    public void testBuildApplyHtmlWithNull() {
        Assert.assertEquals("", TestDialog.buildApplyHtml(null));
    }

    public void testBuildApplyHtmlWithExistingHtml() {
        String html = "<html><body>Hello</body></html>";
        Assert.assertEquals(html, TestDialog.buildApplyHtml(html));
    }

    public void testBuildApplyHtmlWithPartialHtml() {
        String html = "<html lang=\"en\">Hello";
        Assert.assertEquals(html, TestDialog.buildApplyHtml(html));
    }

    public void testBuildApplyHtmlWithText() {
        String text = "Hello World";
        String result = TestDialog.buildApplyHtml(text);
        Assert.assertTrue(result.contains("<body>Hello World</body>"));
        Assert.assertTrue(result.contains("<html>"));
        Assert.assertTrue(result.contains("<style"));
    }

    public void testDialogInstantiation() {
        // Test that dialog can be instantiated without throwing exceptions
        // Note: JCEF might not fully initialize in a headless test environment, 
        // but the constructor and basic component setup should work.
        TestDialog dialog = new TestDialog(getProject(), "Test Content", false);
        Assert.assertNotNull(dialog);
        Assert.assertEquals("TestDialog", dialog.getTitle());
    }
}
