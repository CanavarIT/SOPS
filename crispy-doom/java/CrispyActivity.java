public class CrispyActivity extends org.libsdl.app.SDLActivity {
    @Override protected String[] getLibraries() {
        return new String[] {"SDL2", "SDL2_mixer", "SDL2_net", "crispydoom"};
    }
    @Override protected String[] getArguments() {
        return new String[] {"-iwad", getFilesDir() + "/doom1.wad"};
    }
}
