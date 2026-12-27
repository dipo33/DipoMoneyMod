{ pkgs ? import <nixpkgs> { } }:

let
  # Gradle runs on 25; RetroFuturaGradle compiles and runs the game on the others.
  # Gradle's own JDK downloads don't work on NixOS, so they all come from nixpkgs.
  jdks = with pkgs; [ jdk25 jdk21 jdk17 jdk8 ];

  # Native libraries needed by the Minecraft client (runClient).
  runtimeLibs = with pkgs; [
    libGL
    openal
    libpulseaudio
    libx11
    libxcursor
    libxext
    libxrandr
    libxtst
    libxxf86vm
  ];
in
pkgs.mkShell {
  packages = [ pkgs.jdk25 pkgs.git pkgs.xrandr ];

  JAVA_HOME = "${pkgs.jdk25.home}";
  # Only use the JDKs above. These have to be passed as project properties; plain
  # -Dorg.gradle.java.* in GRADLE_OPTS is ignored.
  GRADLE_OPTS = pkgs.lib.concatMapStringsSep " " (p: "-Dorg.gradle.project.org.gradle.java.installations.${p}") [
    "auto-download=false"
    "auto-detect=false"
    "paths=${pkgs.lib.concatMapStringsSep "," (j: j.home) jdks}"
  ];
  LD_LIBRARY_PATH = pkgs.lib.makeLibraryPath runtimeLibs;
}
