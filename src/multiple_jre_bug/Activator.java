package multiple_jre_bug;

import java.util.stream.Stream;

import org.eclipse.core.runtime.Assert;
import org.eclipse.jdt.launching.JavaRuntime;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;

public class Activator implements BundleActivator {

	private static BundleContext context;

	static BundleContext getContext() {
		return context;
	}

	public void start(BundleContext bundleContext) throws Exception {
		Activator.context = bundleContext;

		var countBefore = countInstalls();

		for (var type : JavaRuntime.getVMInstallTypes()) {
			type.detectInstallLocation();
		}

		var countAfter = countInstalls();
		Assert.isTrue(countBefore == countAfter);
	}

	private static long countInstalls() {
		return Stream.of(JavaRuntime.getVMInstallTypes()).flatMap(t -> Stream.of(t.getVMInstalls())).count();
	}

	public void stop(BundleContext bundleContext) throws Exception {
		Activator.context = null;
	}

}