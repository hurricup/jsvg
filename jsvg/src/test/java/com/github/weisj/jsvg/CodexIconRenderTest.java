/*
 * MIT License
 *
 * Copyright (c) 2026 Jannis Weis
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 */
package com.github.weisj.jsvg;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

import javax.imageio.ImageIO;

import org.junit.jupiter.api.Test;

import com.github.weisj.jsvg.parser.SVGLoader;
import com.github.weisj.jsvg.view.ViewBox;

class CodexIconRenderTest {

    private static final int SIZE = 100;
    private static final String RESOURCE = "icons/codex_upd.svg";

    @Test
    void renderCodexIconOnBlack() throws Exception {
        URL url = Objects.requireNonNull(
                CodexIconRenderTest.class.getResource(RESOURCE),
                "missing test resource: " + RESOURCE);
        SVGDocument document = new SVGLoader().load(url);
        assertNotNull(document, "SVG failed to parse");

        BufferedImage image = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        try {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, SIZE, SIZE);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            document.render(null, g, new ViewBox(0, 0, SIZE, SIZE));
        } finally {
            g.dispose();
        }

        Path outDir = Paths.get(System.getProperty("user.dir"), "build", "test-output");
        Files.createDirectories(outDir);
        String name = System.getProperty("codex.outName", "codex_upd");
        File outFile = outDir.resolve(name + ".png").toFile();
        ImageIO.write(image, "PNG", outFile);
        System.out.println("[CodexIconRenderTest] wrote " + outFile.getAbsolutePath());
    }
}
