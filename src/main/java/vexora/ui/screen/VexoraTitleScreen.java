package vexora.ui.screen;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.text.Text;
import vexora.VexoraClient;
import vexora.ui.Ui;
import vexora.ui.theme.Theme;

/** Animated custom VEXORA menu built from vector-like geometry. */
public final class VexoraTitleScreen extends Screen {
    private int bx, by, bw;
    private final float[] hover = new float[4];
    private long lastFrame = System.nanoTime();
    public VexoraTitleScreen() { super(Text.literal("VEXORA")); }

    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        Theme t = VexoraClient.theme();
        long now = System.nanoTime();
        float dt = Math.min(0.05f, (now-lastFrame)/1_000_000_000f); lastFrame=now;
        ctx.fill(0,0,width,height,0xFF070A12);
        // Soft radial ambient orbs, rendered procedurally (no Minecraft PNG backgrounds).
        for(int orb=0;orb<3;orb++){
            int ox=width*(orb+1)/4, oy=height*(orb==1?1:2)/3;
            for(int r=90;r>8;r-=8){int a=Math.max(1,Math.min(18,(90-r)/4));int col=(a<<24)|(t.accent()&0xFFFFFF);
                for(int yy=-r;yy<=r;yy+=2){int half=(int)Math.sqrt(Math.max(0,r*r-yy*yy));ctx.fill(ox-half,oy+yy,ox+half,oy+yy+2,col);}}
        }
        String brand="VEXORA"; int brandW=textRenderer.getWidth(brand);
        ctx.drawText(textRenderer,brand,(width-brandW)/2,height/2-116,0xFFFFFFFF,false);
        String sub="VISUAL CLIENT  /  0.0.3";ctx.drawText(textRenderer,sub,(width-textRenderer.getWidth(sub))/2,height/2-94,t.accent(),false);
        bw=Math.min(280,Math.max(200,width/3));bx=(width-bw)/2;by=height/2-48;
        button(ctx,"SINGLEPLAYER",0,mouseX,mouseY,t,dt);
        button(ctx,"MULTIPLAYER",1,mouseX,mouseY,t,dt);
        button(ctx,"OPTIONS",2,mouseX,mouseY,t,dt);
        button(ctx,"QUIT GAME",3,mouseX,mouseY,t,dt);
        ctx.drawText(textRenderer,"VEXORA  •  FABRIC  •  1.21.11",12,height-20,0xFF777F91,false);
    }
    private void button(DrawContext ctx,String label,int row,int mx,int my,Theme t,float dt){
        int y=by+row*40;boolean over=mx>=bx&&mx<bx+bw&&my>=y&&my<y+31;
        hover[row]+=((over?1f:0f)-hover[row])*Math.min(1f,dt*13f);
        float k=hover[row];int bg=Theme.mix(t.raised(),Theme.alpha(t.accent(),0x44/255.0),k);
        Ui.round(ctx,bx,y,bw,31,10,bg);
        Ui.round(ctx,bx,y,3,31,2,t.accent());
        if(k>0.01f) Ui.round(ctx,bx+5,y+3,(int)((bw-10)*k),2,1,Theme.alpha(t.accent(),.65));
        int tw=textRenderer.getWidth(label);ctx.drawText(textRenderer,label,bx+(bw-tw)/2,y+11,0xFFF1F3F8,false);
    }
    @Override public boolean mouseClicked(Click click,boolean doubled){
        if(click.button()!=0)return super.mouseClicked(click,doubled);
        double mx=click.x(),my=click.y(),ry=my-by;
        if(mx<bx||mx>=bx+bw||ry<0)return true;
        int row=(int)Math.floor(ry/40.0);double within=ry-row*40.0;
        if(row<0||row>3||within<0||within>=31)return true;
        switch(row){case 0->client.setScreen(new SelectWorldScreen(this));case 1->client.setScreen(new MultiplayerScreen(this));case 2->client.setScreen(new OptionsScreen(this,client.options));case 3->client.scheduleStop();}
        return true;
    }
    @Override public boolean shouldPause(){return false;}
}
