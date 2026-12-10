
package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import org.lwjgl.opengl.GL11;

public class CHCWaypoint {

    public static boolean enabled = true;

    @SubscribeEvent
    public void onRenderWorld(RenderWorldLastEvent event) {

        if (!enabled || CHCState.result == null) return;

        Minecraft mc = Minecraft.getMinecraft();

        if (mc.theWorld == null || mc.thePlayer == null) return;

        RenderManager renderManager = mc.getRenderManager();

        double x = CHCState.result.x + 0.5;
        double z = CHCState.result.z + 0.5;

        double yBottom = 0.0;
        double yTop = 256.0;

        GL11.glPushMatrix();

        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glDisable(GL11.GL_CULL_FACE);

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE);

        GL11.glDepthMask(false);

        drawBeam(x, z, yBottom, yTop, renderManager, 0.45, 0.25F);
        drawBeam(x, z, yBottom, yTop, renderManager, 0.12, 0.85F);

        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_CULL_FACE);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_LIGHTING);
        GL11.glEnable(GL11.GL_TEXTURE_2D);

        GL11.glPopMatrix();
    }

    private void drawBeam(
        double x,
        double z,
        double bottom,
        double top,
        RenderManager rm,
        double width,
        float alpha
    ) {

        double x0 = x - width - rm.viewerPosX;
        double x1 = x + width - rm.viewerPosX;
        double z0 = z - width - rm.viewerPosZ;
        double z1 = z + width - rm.viewerPosZ;

        double y0 = bottom - rm.viewerPosY;
        double y1 = top - rm.viewerPosY;

        Tessellator tess = Tessellator.getInstance();
        WorldRenderer wr = tess.getWorldRenderer();

        wr.begin(7, DefaultVertexFormats.POSITION_COLOR);

        addVertex(wr, x0, y0, z0, alpha);
        addVertex(wr, x1, y0, z0, alpha);
        addVertex(wr, x1, y1, z0, alpha);
        addVertex(wr, x0, y1, z0, alpha);

        addVertex(wr, x1, y0, z1, alpha);
        addVertex(wr, x0, y0, z1, alpha);
        addVertex(wr, x0, y1, z1, alpha);
        addVertex(wr, x1, y1, z1, alpha);

        addVertex(wr, x0, y0, z1, alpha);
        addVertex(wr, x0, y0, z0, alpha);
        addVertex(wr, x0, y1, z0, alpha);
        addVertex(wr, x0, y1, z1, alpha);

        addVertex(wr, x1, y0, z0, alpha);
        addVertex(wr, x1, y0, z1, alpha);
        addVertex(wr, x1, y1, z1, alpha);
        addVertex(wr, x1, y1, z0, alpha);

        tess.draw();
    }

    private void addVertex(
        WorldRenderer wr,
        double x,
        double y,
        double z,
        float alpha
    ) {
        wr.pos(x, y, z)
          .color(0.15F, 0.75F, 1.0F, alpha)
          .endVertex();
    }
}
