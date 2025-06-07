package me.novinity.tether.utils;

import me.novinity.tether.Tether;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.util.Vector;

public class ParticleUtils {
    public static void summonCircle(Location location, Particle particle, double size, int iterations, int waitTimeBetween) {
        for (int d = 0; d <= iterations; d += 1) {
            Location particleLoc = new Location(location.getWorld(), location.getX(), location.getY(), location.getZ());
            particleLoc.setX(location.getX() + Math.cos(d) * size);
            particleLoc.setZ(location.getZ() + Math.sin(d) * size);
            Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), () -> {
                location.getWorld().spawnParticle(particle, particleLoc, 0, 0, 0, 0, 0);
            }, (long) d *waitTimeBetween);
        }
    }

    public static void summonLine(Location startLoc, Location endLoc, Particle particle, int waitTimeBetween) {
        Vector vector = getDirectionBetweenLocations(startLoc, endLoc);
        for (double i = 1; i <= startLoc.distance(endLoc); i += 0.1) {
            vector.multiply(i);
            startLoc.add(vector);
            startLoc.getWorld().spawnParticle(particle, startLoc, 0, 0, 0, 0, 0);
            startLoc.subtract(vector);
            vector.normalize();
        }
    }

    static Vector getDirectionBetweenLocations(Location start, Location end) {
        Vector from = start.toVector();
        Vector to = end.toVector();
        return to.subtract(from);
    }
}
