{ pkgs ? import <nixpkgs> { } }:

let
  # ForgeGradle 3 on Gradle 4.10.3 only works on Java 8.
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
