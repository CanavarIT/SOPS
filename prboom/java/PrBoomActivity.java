public class PrBoomActivity extends org.libsdl.app.SDLActivity {
    @Override protected String[] getLibraries() {
        return new String[] {"SDL2", "SDL2_mixer", "SDL2_net", "prboomplus"};
    }
    @Override protected String[] getArguments() {
        return new String[] {"-iwad", getFilesDir() + "/doom1.wad"};
    }
}
