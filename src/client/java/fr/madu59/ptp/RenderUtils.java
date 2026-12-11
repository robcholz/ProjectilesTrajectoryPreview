package fr.madu59.ptp;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class RenderUtils {

    private static final float LINE_WIDTH = 2.0f;

    public static void renderFilledBox(LevelRenderContext context, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, float[] colorComponents, float alpha) {
        PoseStack matrices = context.poseStack();
        Vec3 camera = context.levelState().cameraRenderState.pos;

        matrices.pushPose();
        matrices.translate(-camera.x, -camera.y, -camera.z);

        float r = colorComponents[0];
        float g = colorComponents[1];
        float b = colorComponents[2];
        context.submitNodeCollector().submitCustomGeometry(matrices, RenderTypes.debugFilledBox(), (pose, consumer) ->
                renderFilledBoxQuads(pose, consumer, (float) minX, (float) minY, (float) minZ, (float) maxX, (float) maxY, (float) maxZ, r, g, b, alpha)
        );

        matrices.popPose();
    }

    public static void renderBox(LevelRenderContext context, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, float[] colorComponents, float alpha) {
        PoseStack matrices = context.poseStack();
        Vec3 camera = context.levelState().cameraRenderState.pos;

        matrices.pushPose();
        matrices.translate(-camera.x, -camera.y, -camera.z);

        float r = colorComponents[0];
        float g = colorComponents[1];
        float b = colorComponents[2];
        context.submitNodeCollector().submitCustomGeometry(matrices, RenderTypes.linesTranslucent(), (pose, lineConsumer) ->
                renderLineBox(pose, lineConsumer, minX, minY, minZ, maxX, maxY, maxZ, r, g, b, alpha)
        );

        matrices.popPose();
    }

    public static void renderVector(PoseStack.Pose pose, VertexConsumer vertexConsumer, Vector3f vector3f, Vec3 vec3, int color) {
        float nx = (float) vec3.x;
        float ny = (float) vec3.y;
        float nz = (float) vec3.z;
        vertexConsumer.addVertex(pose, vector3f).setColor(color).setNormal(pose, nx, ny, nz).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, (float) ((double) vector3f.x() + vec3.x), (float) ((double) vector3f.y() + vec3.y), (float) ((double) vector3f.z() + vec3.z)).setColor(color).setNormal(pose, nx, ny, nz).setLineWidth(LINE_WIDTH);
    }

    private static void renderFilledBoxQuads(PoseStack.Pose pose, VertexConsumer consumer, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, float r, float g, float b, float a) {
        // -Y face
        consumer.addVertex(pose, minX, minY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, minY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, minY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, minY, maxZ).setColor(r, g, b, a);
        // +Y face
        consumer.addVertex(pose, minX, maxY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, maxY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, maxY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, maxY, minZ).setColor(r, g, b, a);
        // -Z face
        consumer.addVertex(pose, minX, minY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, maxY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, maxY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, minY, minZ).setColor(r, g, b, a);
        // +Z face
        consumer.addVertex(pose, maxX, minY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, maxY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, maxY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, minY, maxZ).setColor(r, g, b, a);
        // -X face
        consumer.addVertex(pose, minX, minY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, maxY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, maxY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, minX, minY, minZ).setColor(r, g, b, a);
        // +X face
        consumer.addVertex(pose, maxX, minY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, maxY, minZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, maxY, maxZ).setColor(r, g, b, a);
        consumer.addVertex(pose, maxX, minY, maxZ).setColor(r, g, b, a);
    }

    private static void renderLineBox(PoseStack.Pose pose, VertexConsumer vertexConsumer, double d, double e, double f, double g, double h, double i, float j, float k, float l, float m) {
        renderLineBox(pose, vertexConsumer, d, e, f, g, h, i, j, k, l, m, j, k, l);
    }

    private static void renderLineBox(PoseStack.Pose pose, VertexConsumer vertexConsumer, double d, double e, double f, double g, double h, double i, float j, float k, float l, float m, float n, float o, float p) {
        float q = (float) d;
        float r = (float) e;
        float s = (float) f;
        float t = (float) g;
        float u = (float) h;
        float v = (float) i;
        vertexConsumer.addVertex(pose, q, r, s).setColor(j, o, p, m).setNormal(pose, 1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, r, s).setColor(j, o, p, m).setNormal(pose, 1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, r, s).setColor(n, k, p, m).setNormal(pose, 0.0F, 1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, u, s).setColor(n, k, p, m).setNormal(pose, 0.0F, 1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, r, s).setColor(n, o, l, m).setNormal(pose, 0.0F, 0.0F, 1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, r, v).setColor(n, o, l, m).setNormal(pose, 0.0F, 0.0F, 1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, r, s).setColor(j, k, l, m).setNormal(pose, 0.0F, 1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, u, s).setColor(j, k, l, m).setNormal(pose, 0.0F, 1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, u, s).setColor(j, k, l, m).setNormal(pose, -1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, u, s).setColor(j, k, l, m).setNormal(pose, -1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, u, s).setColor(j, k, l, m).setNormal(pose, 0.0F, 0.0F, 1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, u, v).setColor(j, k, l, m).setNormal(pose, 0.0F, 0.0F, 1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, u, v).setColor(j, k, l, m).setNormal(pose, 0.0F, -1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, r, v).setColor(j, k, l, m).setNormal(pose, 0.0F, -1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, r, v).setColor(j, k, l, m).setNormal(pose, 1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, r, v).setColor(j, k, l, m).setNormal(pose, 1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, r, v).setColor(j, k, l, m).setNormal(pose, 0.0F, 0.0F, -1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, r, s).setColor(j, k, l, m).setNormal(pose, 0.0F, 0.0F, -1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, q, u, v).setColor(j, k, l, m).setNormal(pose, 1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, u, v).setColor(j, k, l, m).setNormal(pose, 1.0F, 0.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, r, v).setColor(j, k, l, m).setNormal(pose, 0.0F, 1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, u, v).setColor(j, k, l, m).setNormal(pose, 0.0F, 1.0F, 0.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, u, s).setColor(j, k, l, m).setNormal(pose, 0.0F, 0.0F, 1.0F).setLineWidth(LINE_WIDTH);
        vertexConsumer.addVertex(pose, t, u, v).setColor(j, k, l, m).setNormal(pose, 0.0F, 0.0F, 1.0F).setLineWidth(LINE_WIDTH);
    }
}
