/**
 * The MIT License
 *
 * Copyright (C) 2022 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.roboter;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

import java.awt.GraphicsEnvironment;
import java.awt.HeadlessException;
import java.awt.IllegalComponentStateException;
import java.awt.Point;
import java.awt.Robot;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * The unit test class for the class {@link MouseExtensions}
 */
public class MouseExtensionsTest
{

	/**
	 * Test method for {@link MouseExtensions#getMousePosition()}
	 */
	@Test
	public void testGetMousePosition()
	{
		try
		{
			Point currentMousePosition;

			currentMousePosition = MouseExtensions.getMousePosition();
			assertNotNull(currentMousePosition);
		}
		catch (HeadlessException e)
		{
			java.util.logging.Logger logger = java.util.logging.Logger
				.getLogger(this.getClass().getName());
			logger.info("Ignoring Headless exception.");
		}
	}

	@Test
	@DisplayName("today: asking about a component that is not showing throws (#29)")
	void isMouseWithin_throws_whenTheComponentIsNotShowing()
	{
		assertThrows(IllegalComponentStateException.class,
			() -> MouseExtensions.isMouseWithin(new JPanel()));
	}

	@Test
	@DisplayName("the pointer is within a shown component while it rests on it, and not once it left")
	void isMouseWithin_followsThePointer_whenTheComponentIsShowing() throws Exception
	{
		assumeFalse(GraphicsEnvironment.isHeadless(), "the pointer needs a display");
		AtomicReference<JFrame> frameReference = new AtomicReference<>();
		AtomicReference<JPanel> panelReference = new AtomicReference<>();
		SwingUtilities.invokeAndWait(() -> {
			JPanel panel = new JPanel();
			JFrame frame = new JFrame("MouseExtensionsTest");
			frame.add(panel);
			frame.setBounds(160, 180, 240, 160);
			frame.setVisible(true);
			frameReference.set(frame);
			panelReference.set(panel);
		});
		try
		{
			Robot robot = new Robot();
			robot.waitForIdle();
			AtomicReference<Point> centre = new AtomicReference<>();
			SwingUtilities.invokeAndWait(() -> {
				JPanel panel = panelReference.get();
				Point onScreen = panel.getLocationOnScreen();
				centre.set(new Point(onScreen.x + panel.getWidth() / 2,
					onScreen.y + panel.getHeight() / 2));
			});
			AtomicBoolean within = new AtomicBoolean();

			robot.mouseMove(centre.get().x, centre.get().y);
			robot.waitForIdle();
			SwingUtilities.invokeAndWait(
				() -> within.set(MouseExtensions.isMouseWithin(panelReference.get())));
			assertTrue(within.get(), "the pointer rests on the panel's centre");

			robot.mouseMove(centre.get().x + 400, centre.get().y + 300);
			robot.waitForIdle();
			SwingUtilities.invokeAndWait(
				() -> within.set(MouseExtensions.isMouseWithin(panelReference.get())));
			assertFalse(within.get(), "the pointer left the panel");
		}
		finally
		{
			SwingUtilities.invokeAndWait(() -> frameReference.get().dispose());
		}
	}
}
