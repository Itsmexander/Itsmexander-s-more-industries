package xpp.moreIndustry;

import com.fs.starfarer.api.campaign.econ.Industry;
import com.fs.starfarer.api.combat.MutableStat;
import com.fs.starfarer.api.impl.campaign.econ.impl.BaseIndustry;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import java.awt.Color;

public class Protective_gear extends BaseIndustry {
    private String fakeid = "Protective_gear_cond";
    private float hazard = 25.0F;

    public void apply() {
        super.apply(true);
        int size = this.market.getSize();
        this.demand("heavy_machinery", size - 2, "Base value for colony size");
        this.demand("metals", size - 2, "Base value for colony size");
        this.demand("rare_metals", size - 2, "Base value for colony size");
        this.demand("supplies", size - 2, "Base value for colony size");
        if (this.isFunctional()) {
            this.market.addCondition(this.fakeid);
        }

    }

    public void unapply() {
        super.unapply();
        if (this.market.hasCondition(this.fakeid)) {
            this.market.removeCondition(this.fakeid);
        }

    }

    protected boolean hasPostDemandSection(boolean hasDemand, Industry.IndustryTooltipMode mode) {
        return mode != IndustryTooltipMode.NORMAL || this.isFunctional();
    }

    protected void addPostDemandSection(TooltipMakerAPI tooltip, boolean hasDemand, Industry.IndustryTooltipMode mode) {
        if (mode != IndustryTooltipMode.NORMAL || this.isFunctional()) {
            this.addHazardPostDemandSection(tooltip, mode);
        }

    }

    protected void addHazardPostDemandSection(TooltipMakerAPI tooltip, Industry.IndustryTooltipMode mode) {
        Color h = Misc.getHighlightColor();
        float opad = 10.0F;
        MutableStat fake = new MutableStat(0.0F);
        fake.modifyFlat("2", this.hazard, this.getNameForModifier());
        String totalStr = "" + this.hazard;
        float pad = 3.0F;
        tooltip.addPara("Hazard Reduction: %s", opad, h, new String[]{totalStr});
        tooltip.addStatModGrid(400.0F, 35.0F, opad, pad, fake, new TooltipMakerAPI.StatModValueGetter() {
            public String getPercentValue(MutableStat.StatMod mod) {
                return null;
            }

            public String getMultValue(MutableStat.StatMod mod) {
                return null;
            }

            public Color getModColor(MutableStat.StatMod mod) {
                return mod.value < 0.0F ? Misc.getNegativeHighlightColor() : null;
            }

            public String getFlatValue(MutableStat.StatMod mod) {
                return null;
            }
        });
    }

    protected void applyAlphaCoreModifiers() {
        this.fakeid = "Protective_gear_cond";
    }

    protected void applyNoAICoreModifiers() {
        this.fakeid = "Protective_gear_cond";
    }
}
