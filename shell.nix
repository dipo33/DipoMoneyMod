{ pkgs ? import <nixpkgs> { } }:

let
  # The game needs Java 8, and Gradle 7.3.3 with ForgeGradle 5.1 runs on it too.
  jdk = pkgs.jdk8;

  # Native libraries needed by the Minecraft client (runClient).
  runtimeLibs = with pkgs; [
    libGL
    openal
    libpulseaudio
    libx11
    libxcursor
    libxext
    libxi
    libxinerama
    libxrandr
    libxrender
    libxtst
    libxxf86vm
  ];
in
pkgs.mkShell {
  packages = [ jdk pkgs.git pkgs.xrandr ];

  JAVA_HOME = "${jdk.home}";
  LD_LIBRARY_PATH = pkgs.lib.makeLibraryPath runtimeLibs;
}
