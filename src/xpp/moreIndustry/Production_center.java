package xpp.moreIndustry;

import com.fs.starfarer.api.campaign.econ.Industry;
import com.fs.starfarer.api.campaign.econ.MutableCommodityQuantity;
import com.fs.starfarer.api.combat.MutableStat;
import com.fs.starfarer.api.impl.campaign.econ.impl.BaseIndustry;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import java.awt.Color;

public class Production_center extends BaseIndustry {
    private float sBonus = 1.0F;

    public void apply() {
        super.apply(true);
        int size = this.market.getSize();

        for(Industry I : this.getMarket().getIndustries()) {
            if (I != this) {
                for(MutableCommodityQuantity s : I.getAllSupply()) {
                    this.supply(s.getCommodityId(), s.getQuantity().getModifiedInt() + 1, "Increased Value from other industry");
                }
            }
        }

        if (!this.isFunctional()) {
            this.supply.clear();
        }

    }

    public void unapply() {
        super.unapply();
    }

    protected boolean hasPostDemandSection(boolean hasDemand, Industry.IndustryTooltipMode mode) {
        return mode != IndustryTooltipMode.NORMAL || this.isFunctional();
    }

    protected void addPostDemandSection(TooltipMakerAPI tooltip, boolean hasDemand, Industry.IndustryTooltipMode mode) {
        if (mode != IndustryTooltipMode.NORMAL || this.isFunctional()) {
            this.addSupplyPostDemandSection(tooltip, mode);
        }

    }

    protected void addSupplyPostDemandSection(TooltipMakerAPI tooltip, Industry.IndustryTooltipMode mode) {
        Color h = Misc.getHighlightColor();
        float opad = 10.0F;
        MutableStat fake = new MutableStat(0.0F);
        fake.modifyFlat("2", this.sBonus, this.getNameForModifier());
        String totalStr = "" + this.sBonus;
        float pad = 3.0F;
        tooltip.addPara("Increases Production By: %s", opad, h, new String[]{totalStr});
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
}
