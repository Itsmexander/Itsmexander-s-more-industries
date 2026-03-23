package xpp.moreIndustry;

import com.fs.starfarer.api.impl.campaign.econ.impl.BaseIndustry;

public class Scrap_center extends BaseIndustry {
    public void apply() {
        super.apply(true);
        int size = this.market.getSize();
        this.demand("heavy_machinery", size - 1, "Base value for colony size");
        this.demand("ships", size - 1, "Base value for colony size");
        this.supply("rare_metals", size - 3, "Base value for colony size");
        this.supply("metals", size - 1, "Base value for colony size");
        if (!this.isFunctional()) {
            this.supply.clear();
        }

    }

    public void unapply() {
        super.unapply();
    }
}
